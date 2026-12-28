package com.eightworlds;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 8 Worlds — восемь измерений с разной генерацией для Minecraft 1.21.1 (Fabric).
 *
 * Сами измерения описаны данными (data/eightworlds/dimension и dimension_type),
 * код отвечает только за блок-портал, ключи и команду /worlds.
 */
public class EightWorlds implements ModInitializer {
	public static final String MOD_ID = "eightworlds";
	public static final Logger LOGGER = LoggerFactory.getLogger("8 Worlds");

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		ModBlocks.init();
		GroveBlocks.init();
		LifeForest.init();
		GroveTransport.init();
		ModItems.init();
		WorldTravel.init();
		ModCommands.init();
		LOGGER.info("[8 Worlds] загружено миров: {}", Worlds.count());
	}
}
