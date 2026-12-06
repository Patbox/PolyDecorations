package eu.pb4.polydecorations.block;

import eu.pb4.polydecorations.ModInit;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

public class DecorationsBlockSoundSets {
    public static final ResourceKey<BlockSoundSet> CARDBOARD = of("cardboard");

    private static ResourceKey<BlockSoundSet> of(String path) {
        return ResourceKey.create(Registries.BLOCK_SOUND_SET, ModInit.id(path));
    }
}
