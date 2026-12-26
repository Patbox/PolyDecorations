
package eu.pb4.polydecorations.recipe;

import com.mojang.serialization.MapCodec;
import eu.pb4.polydecorations.item.DecorationsItemTags;
import eu.pb4.polydecorations.item.DecorationsItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

import java.util.List;

public class SleepingBagDyeRecipe extends CustomRecipe {
    public static final MapCodec<SleepingBagDyeRecipe> CODEC =
            CraftingBookCategory.CODEC.fieldOf("category")
                    .xmap(SleepingBagDyeRecipe::new, SleepingBagDyeRecipe::category);

    public SleepingBagDyeRecipe(CraftingBookCategory category) {
        super();
    }

    private DyeColor getDyeColor(DyeItem dye) {
        var id = BuiltInRegistries.ITEM.getKey(dye);
        return DyeColor.byName(id.getPath().replace("_dye", ""), null);
    }

    @Override
    public boolean matches(CraftingInput input, @NonNull Level world) {
        ItemStack sleepingBag = ItemStack.EMPTY;
        DyeColor dyeColor = null;

        for (var stack : input.items()) {
            if (stack.isEmpty()) {
                continue;
            }

            if (stack.is(DecorationsItemTags.SLEEPING_BAGS)) {
                if (!sleepingBag.isEmpty()) return false;
                sleepingBag = stack;
            } else {
                DyeColor color = stack.get(DataComponents.DYE);

                if (color == null || dyeColor != null) return false;
                dyeColor = color;
            }
        }

        if (sleepingBag.isEmpty() || dyeColor == null) {
            return false;
        }

        DyeColor sleepingBagColor =
                DecorationsItems.SLEEPING_BAG_COLORS.get(sleepingBag.getItem());

        if (sleepingBagColor == null) {
            return false;
        }

        return !sleepingBagColor.equals(dyeColor);
    }

    @Override
    public @NonNull ItemStack assemble(CraftingInput input) {
        for (var stack : input.items()) {
            if (stack.is(DecorationsItemTags.SLEEPING_BAGS)) {
                continue;
            }

            DyeColor color = stack.get(DataComponents.DYE);

            if (color != null) {
                var sleepingBag = DecorationsItems.SLEEPING_BAG.get(color);
                return sleepingBag != null
                        ? sleepingBag.getDefaultInstance()
                        : ItemStack.EMPTY;
            }
        }

        return ItemStack.EMPTY;
    }

    @Override
    public @NonNull List<RecipeDisplay> display() {
        return List.of();
    }

    @SuppressWarnings("rawtypes")
    @Override
    public @NonNull RecipeSerializer getSerializer() {
        return DecorationsRecipeSerializers.SLEEPING_BAG_DYE;
    }
}
