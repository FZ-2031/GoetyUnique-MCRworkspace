package net.mcreator.goetyunique.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.fml.ModList;

import net.mcreator.goetyunique.block.entity.ObsidianBeaconBlockEntity;

public class OBSBBlockEntityFactory {
	public static BlockEntity create(BlockPos pos, BlockState state) {
		if (ModList.get() != null && ModList.get().isLoaded("goety")) {
			try {
				Class<?> clazz = Class.forName("net.mcreator.goetyunique.blockentity.GoetyObsidianBeaconBlockEntity");
				return (BlockEntity) clazz.getConstructor(BlockPos.class, BlockState.class).newInstance(pos, state);
			} catch (ReflectiveOperationException e) {
				throw new RuntimeException("Failed to create Goety bridge block entity", e);
			}
		}
		return new ObsidianBeaconBlockEntity(pos, state);
	}
}
