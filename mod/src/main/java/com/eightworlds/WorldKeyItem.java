package com.eightworlds;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Ключ мира.
 * <ul>
 *     <li>ПКМ по блоку — ставит портал 2x3 в выбранный мир;</li>
 *     <li>Shift + ПКМ — сразу телепорт.</li>
 * </ul>
 */
public class WorldKeyItem extends Item {
	private final int world;

	public WorldKeyItem(int world, Properties properties) {
		super(properties);
		this.world = world;
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		Level level = context.getLevel();
		Player player = context.getPlayer();
		BlockPos pos = context.getClickedPos();
		Direction face = context.getClickedFace();

		if (player != null && player.isShiftKeyDown()) {
			if (!level.isClientSide) {
				WorldTravel.travel(player, this.world);
			}

			return InteractionResult.SUCCESS;
		}

		if (face.getAxis().isVertical()) {
			if (!level.isClientSide && player != null) {
				player.displayClientMessage(Component.translatable("item.eightworlds.key.need_wall"), true);
			}

			return InteractionResult.FAIL;
		}

		if (level.isClientSide) {
			return InteractionResult.SUCCESS;
		}

		Direction right = face.getClockWise();
		BlockPos base = pos.relative(face);
		int placed = 0;

		for (int dx = 0; dx < 2; dx++) {
			for (int dy = 0; dy < 3; dy++) {
				BlockPos target = base.relative(right, dx).above(dy);

				if (level.getBlockState(target).canBeReplaced()) {
					BlockState portal = ModBlocks.WORLD_PORTAL.defaultBlockState()
							.setValue(ModBlocks.WORLD, this.world);
					level.setBlockAndUpdate(target, portal);
					placed++;
				}
			}
		}

		if (placed == 0) {
			if (player != null) {
				player.displayClientMessage(Component.translatable("item.eightworlds.key.no_room"), true);
			}

			return InteractionResult.FAIL;
		}

		level.playSound(null, pos, SoundEvents.END_PORTAL_SPAWN, SoundSource.BLOCKS, 0.8F, 1.3F);

		if (player != null) {
			player.displayClientMessage(
					Component.translatable("item.eightworlds.key.placed", Worlds.nameRu(this.world)), true);
		}

		return InteractionResult.SUCCESS;
	}
}
