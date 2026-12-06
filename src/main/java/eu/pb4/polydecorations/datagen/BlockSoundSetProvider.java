package eu.pb4.polydecorations.datagen;

import eu.pb4.polydecorations.block.DecorationsBlockSoundSets;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.sounds.BlockSoundCollection;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;

import java.util.concurrent.CompletableFuture;

public class BlockSoundSetProvider extends FabricDynamicRegistryProvider {
    public BlockSoundSetProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        var wood = registries.getOrThrow(BlockSoundSets.WOOD).value();

        entries.add(DecorationsBlockSoundSets.CARDBOARD, new BlockSoundSet(0.6f, 1.44f, wood.breakSound(), wood.stepSound(), wood.placeSound(), wood.hitSound(), wood.fallSound()));
    }

    @Override
    public String getName() {
        return "blocksoundsets";
    }
}
