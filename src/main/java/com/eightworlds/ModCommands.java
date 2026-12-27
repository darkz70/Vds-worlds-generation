package com.eightworlds;

import com.mojang.brigadier.arguments.IntegerArgumentType;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

/** /worlds list | /worlds tp &lt;0-8&gt; | /worlds home */
public final class ModCommands {
	public static void init() {
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
				dispatcher.register(Commands.literal("worlds")
						.requires(source -> source.hasPermission(2))
						.then(Commands.literal("list").executes(context -> {
							CommandSourceStack source = context.getSource();
							source.sendSuccess(() -> Component.literal("8 Worlds · " + Worlds.count() + " миров:"), false);

							for (int i = 1; i <= Worlds.count(); i++) {
								final int n = i;
								source.sendSuccess(() -> Component.literal(
										"  " + n + ". " + Worlds.nameRu(n) + "  (" + Worlds.aspect(n) + ")"), false);
							}

							return 1;
						}))
						.then(Commands.literal("home").executes(context -> {
							WorldTravel.travel(context.getSource().getPlayerOrException(), 0);
							return 1;
						}))
						.then(Commands.literal("tp")
								.then(Commands.argument("world", IntegerArgumentType.integer(0, Worlds.count()))
										.executes(context -> {
											int n = IntegerArgumentType.getInteger(context, "world");
											WorldTravel.travel(context.getSource().getPlayerOrException(), n);
											return 1;
										})))));
	}

	private ModCommands() {
	}
}
