package com.eightworlds;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public final class ModBlocks {
	/** 0 — обычный мир, 1..11 — миры-аспекты. */
	public static final IntegerProperty WORLD = IntegerProperty.create("world", 0, 11);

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
