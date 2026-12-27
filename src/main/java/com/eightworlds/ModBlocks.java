package com.eightworlds;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

/**
 * Блоки мода: портал и по три собственных блока на каждый аспект —
 * порода (stone), почва (soil) и кристалл (crystal).
 * <p>
 * Материалы имеют отдельные текстуры 16×16 для каждого аспекта.
 */
public final class ModBlocks {
	/** 0 — обычный мир, 1..13 — миры-аспекты. */
	public static final IntegerProperty WORLD = IntegerProperty.create("world", 0, Worlds.count());

	public static final Block WORLD_PORTAL = new Block(BlockBehaviour.Properties.of()
			.noCollission()
			.noOcclusion()
			.strength(0.5F)
			.lightLevel(state -> 11)
			.sound(SoundType.GLASS));

	/** Порода/почва/кристалл, порядок = {@link Worlds#IDS}. */
	public static final Block[] STONE = new Block[Worlds.count()];
	public static final Block[] SOIL = new Block[Worlds.count()];
	public static final Block[] CRYSTAL = new Block[Worlds.count()];

	public static final Block[] GRASS = new Block[Worlds.count()];
	public static final Block[] SAND = new Block[Worlds.count()];
	public static final Block[] SANDSTONE = new Block[Worlds.count()];
	public static final Block[] PATH = new Block[Worlds.count()];
	public static final Block[] BRICKS = new Block[Worlds.count()];

	public static void init() {
		Registry.register(BuiltInRegistries.BLOCK, EightWorlds.id("world_portal"), WORLD_PORTAL);

		for (int i = 0; i < Worlds.count(); i++) {
			String id = Worlds.IDS[i];
			STONE[i] = block(id + "_stone", BlockBehaviour.Properties.of()
					.requiresCorrectToolForDrops()
					.strength(1.6F, 6.0F)
					.sound(SoundType.STONE));
			SOIL[i] = block(id + "_soil", BlockBehaviour.Properties.of()
					.strength(0.55F)
					.sound(SoundType.GRAVEL));
			CRYSTAL[i] = block(id + "_crystal", BlockBehaviour.Properties.of()
					.requiresCorrectToolForDrops()
					.strength(3.0F, 8.0F)
					.lightLevel(state -> 12)
					.sound(SoundType.AMETHYST));
			GRASS[i] = block(id + "_grass", BlockBehaviour.Properties.of().strength(0.6F).sound(SoundType.GRASS));
			SAND[i] = block(id + "_sand", new WorldSandBlock(BlockBehaviour.Properties.of().strength(0.5F).sound(SoundType.SAND)));
			SANDSTONE[i] = block(id + "_sandstone", BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(0.8F).sound(SoundType.STONE));
			PATH[i] = block(id + "_path", new WorldPathBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.65F).sound(SoundType.GRAVEL)));
			BRICKS[i] = block(id + "_bricks", BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(SoundType.STONE));
		}
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.BUILDING_BLOCKS).register(entries -> {
			for (Block[] group : new Block[][] { GRASS, SAND, SANDSTONE, PATH, BRICKS }) {
				for (Block block : group) entries.accept(block);
			}
		});
	}

	private static Block block(String name, BlockBehaviour.Properties properties) {
		return block(name, new Block(properties));
	}

	private static Block block(String name, Block block) {
		Registry.register(BuiltInRegistries.BLOCK, EightWorlds.id(name), block);
		ModItems.registerBlockItem(name, block);
		return block;
	}

	private ModBlocks() {
	}
}
