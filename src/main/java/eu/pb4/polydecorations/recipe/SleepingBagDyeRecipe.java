
package eu.pb4.polydecorations.recipe;

import com.mojang.serialization.MapCodec;
import eu.pb4.polydecorations.item.DecorationsItems;
import net.minecraft.core.component.DataComponents;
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

    @Override
    public boolean matches(CraftingInput input, @NonNull Level world) {
        boolean hasSleepingBag = false;
        boolean hasDye = false;

        for (var stack : input.items()) {
            if (stack.isEmpty()) {
                continue;
            }

            if (DecorationsItems.SLEEPING_BAG.values().stream()
                    .anyMatch(stack::is)) {
                if (hasSleepingBag) return false;
                hasSleepingBag = true;
            } else if (stack.getItem() instanceof DyeItem) {
                if (hasDye) return false;
                hasDye = true;
            } else {
                return false;
            }
        }

        return hasSleepingBag && hasDye;
    }

    @Override
    public @NonNull ItemStack assemble(CraftingInput input) {
        for (var stack : input.items()) {
            DyeColor color = stack.get(DataComponents.DYE);
            if (color != null) {
                var sleepingBag = DecorationsItems.SLEEPING_BAG.get(color);
                return sleepingBag != null ? sleepingBag.getDefaultInstance() : ItemStack.EMPTY;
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
