package com.eightworlds;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

/**
 * Блоки мода: портал и по три собственных блока на каждый аспект —
 * порода (stone), почва (soil) и кристалл (crystal).
 * <p>
 * Текстуры нарисованы вручную (16×16), по одному мотиву на аспект.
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
		}
	}

	private static Block block(String name, BlockBehaviour.Properties properties) {
		Block block = new Block(properties);
		Registry.register(BuiltInRegistries.BLOCK, EightWorlds.id(name), block);
		ModItems.registerBlockItem(name, block);
		return block;
	}

	private ModBlocks() {
	}
}
