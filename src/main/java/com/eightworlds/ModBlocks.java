package com.eightworlds;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

/**
 * Блоки мода: только портал между мирами.
 * Сами миры собраны из ванильных блоков (см. README), поэтому своих материалов нет.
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

	public static void init() {
		Registry.register(BuiltInRegistries.BLOCK, EightWorlds.id("world_portal"), WORLD_PORTAL);
	}

	private ModBlocks() {
	}
}
