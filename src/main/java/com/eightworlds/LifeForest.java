package com.eightworlds;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class LifeForest {
    public static void init() {
        Block[] flowers = new Block[2];
        String[] names = {"life_sunbell", "life_moonbloom"};
        for (int i = 0; i < names.length; i++) {
            Block flower = new GrovePlantBlock(BlockBehaviour.Properties.of()
                    .noCollission().noOcclusion().instabreak().sound(SoundType.GRASS));
            flowers[i] = Registry.register(BuiltInRegistries.BLOCK, EightWorlds.id(names[i]), flower);
            ModItems.registerBlockItem(names[i], flower);
        }
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(entries -> {
            for (Block flower : flowers) entries.accept(flower);
        });
    }

    private LifeForest() {}
}
