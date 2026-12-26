package net.mcreator.goetyunique.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;

public class GUNBTUtils {

    public static double getBlockNBTNumber(LevelAccessor world, BlockPos pos, String tag) {
        BlockEntity be = world.getBlockEntity(pos);
        if (be != null && be.getPersistentData().contains(tag))
            return be.getPersistentData().getDouble(tag);
        return 0.0D;
    }

    public static String getBlockNBTString(LevelAccessor world, BlockPos pos, String tag) {
        BlockEntity be = world.getBlockEntity(pos);
        if (be != null && be.getPersistentData().contains(tag))
            return be.getPersistentData().getString(tag);
        return "";
    }
}
