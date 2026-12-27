package com.eightworlds;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public final class ModItems {
	public static final Item[] KEYS = new Item[Worlds.count()];
	public static Item KEY_HOME;

	public static void init() {
		for (int i = 0; i < Worlds.count(); i++) {
			KEYS[i] = register("key_" + Worlds.IDS[i],
					new WorldKeyItem(i + 1, new Item.Properties().stacksTo(1)));
		}
		KEY_HOME = register("key_home", new WorldKeyItem(0, new Item.Properties().stacksTo(1)));
	}

	/** Предмет-блок для собственных блоков аспектов. */
	static void registerBlockItem(String name, Block block) {
		register(name, new BlockItem(block, new Item.Properties()));
	}

	private static Item register(String name, Item item) {
		return Registry.register(BuiltInRegistries.ITEM, EightWorlds.id(name), item);
	}

	private ModItems() {
	}
}
