package com.eightworlds;

import java.util.Optional;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.WoodType;

public final class GroveBlocks {
    public static final String[] SUFFIXES = {
        "grove_soil", "grove_grass", "oak_log", "oak_wood", "stripped_oak_log",
        "stripped_oak_wood", "oak_leaves", "oak_planks", "oak_fence", "oak_slab",
        "oak_stairs", "oak_fence_gate", "grove_plant", "oak_sapling"
    };
    public static final Block[][] BLOCKS = new Block[Worlds.count()][SUFFIXES.length];

    private static Block register(String id, Block block) {
        Registry.register(BuiltInRegistries.BLOCK, EightWorlds.id(id), block);
        ModItems.registerBlockItem(id, block);
        return block;
    }

    private static BlockBehaviour.Properties wood() {
        return BlockBehaviour.Properties.of().strength(2.0F, 3.0F).sound(SoundType.WOOD);
    }

    public static void init() {
        for (int i = 0; i < Worlds.count(); i++) {
            String id = Worlds.IDS[i] + "_";
            Block[] b = BLOCKS[i];
            b[0] = register(id + "grove_soil", new Block(BlockBehaviour.Properties.of().strength(0.55F).sound(SoundType.GRAVEL)));
            b[1] = register(id + "grove_grass", new Block(BlockBehaviour.Properties.of().strength(0.6F).sound(SoundType.GRASS)));
            b[2] = register(id + "oak_log", new RotatedPillarBlock(wood()));
            b[3] = register(id + "oak_wood", new RotatedPillarBlock(wood()));
            b[4] = register(id + "stripped_oak_log", new RotatedPillarBlock(wood()));
            b[5] = register(id + "stripped_oak_wood", new RotatedPillarBlock(wood()));
            b[6] = register(id + "oak_leaves", new LeavesBlock(BlockBehaviour.Properties.of()
                    .strength(0.2F).randomTicks().noOcclusion().sound(SoundType.GRASS)));
            b[7] = register(id + "oak_planks", new Block(wood()));
            b[8] = register(id + "oak_fence", new FenceBlock(wood()));
            b[9] = register(id + "oak_slab", new SlabBlock(wood()));
            b[10] = register(id + "oak_stairs", new GroveStairBlock(b[7].defaultBlockState(), wood()));
            b[11] = register(id + "oak_fence_gate", new FenceGateBlock(WoodType.OAK, wood()));
            BlockBehaviour.Properties plant = BlockBehaviour.Properties.of().noCollission().noOcclusion()
                    .instabreak().sound(SoundType.GRASS);
            b[12] = register(id + "grove_plant", Worlds.IDS[i].equals("oceans")
                    ? new GroveAquaticPlantBlock(plant) : new GrovePlantBlock(plant));
            String world = Worlds.IDS[i];
            var tree = ResourceKey.create(Registries.CONFIGURED_FEATURE, EightWorlds.id(world + "_grove_tree"));
            var grower = new TreeGrower("eightworlds_" + world + "_oak", Optional.empty(), Optional.of(tree), Optional.empty());
            b[13] = register(id + "oak_sapling", new GroveSaplingBlock(grower, BlockBehaviour.Properties.of()
                    .noCollission().noOcclusion().randomTicks().instabreak().sound(SoundType.GRASS)));
            StrippableBlockRegistry.register(b[2], b[4]);
            StrippableBlockRegistry.register(b[3], b[5]);
            if (!world.equals("ashen")) {
                var fire = FlammableBlockRegistry.getDefaultInstance();
                for (int k : new int[]{2, 3, 4, 5}) fire.add(b[k], 5, 5);
                for (int k : new int[]{7, 8, 9, 10, 11}) fire.add(b[k], 5, 20);
                fire.add(b[6], 30, 60);
                fire.add(b[13], 30, 60);
            }
        }
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries -> {
            for (Block[] group : BLOCKS)
                for (int k : new int[]{2, 3, 4, 5, 7, 8, 9, 10, 11}) entries.accept(group[k]);
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(entries -> {
            for (Block[] group : BLOCKS)
                for (int k : new int[]{0, 1, 6, 12, 13}) entries.accept(group[k]);
        });
    }

    private GroveBlocks() {}
}
