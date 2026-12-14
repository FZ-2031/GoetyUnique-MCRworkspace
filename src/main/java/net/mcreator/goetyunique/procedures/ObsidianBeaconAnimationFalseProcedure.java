package net.mcreator.goetyunique.procedures;

import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public class ObsidianBeaconAnimationFalseProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z) {
		return !getBlockNBTLogic(world, BlockPos.containing(x, y, z), "Cooling") && getBlockNBTNumber(world, BlockPos.containing(x, y, z), "Ticks") > 0;
	}

	private static boolean getBlockNBTLogic(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return blockEntity.getPersistentData().getBoolean(tag);
		return false;
	}

	private static double getBlockNBTNumber(LevelAccessor world, BlockPos pos, String tag) {
		BlockEntity blockEntity = world.getBlockEntity(pos);
		if (blockEntity != null)
			return blockEntity.getPersistentData().getDouble(tag);
		return -1;
	}
}