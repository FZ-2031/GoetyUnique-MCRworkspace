package net.mcreator.goetyunique.procedures;

import org.checkerframework.checker.units.qual.cd;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

public class BeaconDisplayTextProcedure {
	public static String execute(Entity entity) {
		if (entity == null)
			return "";
		Entity e = null;
		BlockState b = Blocks.AIR.defaultBlockState();
		String time = "";
		double cooldown = 0;
		double count = 0;
		e = entity;
		b = entity.level().getBlockState(net.minecraft.core.BlockPos.containing(entity.pick(8.0D, 1.0F, false).getLocation())).getBlock().defaultBlockState();
		time = ((java.util.function.Supplier<String>) () -> {
			net.minecraft.world.phys.HitResult _hit = entity.pick(8.0D, 1.0F, false);
			if (!(_hit instanceof net.minecraft.world.phys.BlockHitResult _bhit))
				return "0:00";
			net.minecraft.world.level.block.entity.BlockEntity _be = entity.level().getBlockEntity(_bhit.getBlockPos());
			if (_be == null)
				return "0:00";
			double cd = _be.getPersistentData().getDouble("Cooldown");
			return String.format("%d:%02d", (int) (cd / 1200), (int) (cd % 1200 / 20));
		}).get();
		return Component.translatable("hud.goety_unique.cooldown").getString() + "" + time;
	}
}