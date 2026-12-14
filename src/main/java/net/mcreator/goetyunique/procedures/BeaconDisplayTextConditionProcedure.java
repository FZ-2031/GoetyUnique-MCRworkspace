package net.mcreator.goetyunique.procedures;

import net.minecraft.world.entity.Entity;

public class BeaconDisplayTextConditionProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		Entity e = null;
		e = entity;
		return ((java.util.function.Supplier<Boolean>) () -> {
			net.minecraft.world.phys.HitResult _hit = entity.pick(8.0D, 1.0F, false);
			if (_hit instanceof net.minecraft.world.phys.BlockHitResult _bhit)
				return entity.level().getBlockState(_bhit.getBlockPos()).getBlock() == net.mcreator.goetyunique.init.GoetyUniqueModBlocks.OBSIDIAN_BEACON.get();
			return false;
		}).get();
	}
}