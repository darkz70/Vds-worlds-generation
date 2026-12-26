package com.eightworlds;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Телепорт между мирами.
 * <p>
 * Сам перенос делает ванильная функция {@code eightworlds:tp/N}
 * (execute in ... run spreadplayers ...) — так позиция всегда безопасная,
 * а логика остаётся в данных, а не в коде.
 */
public final class WorldTravel {
	private static final Map<UUID, Integer> COOLDOWN = new HashMap<>();
	private static final int PORTAL_COOLDOWN_TICKS = 60;

	public static void init() {
		ServerTickEvents.END_SERVER_TICK.register(WorldTravel::onServerTick);
	}

	private static void onServerTick(MinecraftServer server) {
		int tick = server.getTickCount();

		for (ServerLevel level : server.getAllLevels()) {
			for (ServerPlayer player : level.players()) {
				int world = portalWorldAt(level, player.blockPosition());

				if (world == Integer.MIN_VALUE) {
					continue;
				}

				Integer last = COOLDOWN.get(player.getUUID());

				if (last != null && tick - last < PORTAL_COOLDOWN_TICKS) {
					continue;
				}

				travel(player, world);
			}
		}
	}

	private static int portalWorldAt(ServerLevel level, BlockPos pos) {
		BlockState state = level.getBlockState(pos);

		if (!state.is(ModBlocks.WORLD_PORTAL)) {
			state = level.getBlockState(pos.above());
		}

		if (!state.is(ModBlocks.WORLD_PORTAL)) {
			return Integer.MIN_VALUE;
		}

		return state.getValue(ModBlocks.WORLD);
	}

	/** world = 0 — обычный мир, 1..8 — миры мода. */
	public static void travel(Player player, int world) {
		if (!(player instanceof ServerPlayer serverPlayer)) {
			return;
		}

		MinecraftServer server = serverPlayer.getServer();

		if (server == null) {
			return;
		}

		COOLDOWN.put(serverPlayer.getUUID(), server.getTickCount());
		CommandSourceStack source = serverPlayer.createCommandSourceStack()
				.withPermission(4)
				.withSuppressedOutput();
		server.getCommands().performPrefixedCommand(source, "function " + Worlds.functionFor(world));
	}

	private WorldTravel() {
	}
}
