package net.mcreator.goetyunique.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleTypes;

import net.mcreator.goetyunique.init.GoetyUniqueModParticleTypes;
import net.mcreator.goetyunique.entity.VoidArrowEntity;
import net.mcreator.goetyunique.entity.ThunderArrowEntity;
import net.mcreator.goetyunique.entity.GiantFireworkEntity;

public class GiantFireworksParticleProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity immediatesourceentity) {
		if (immediatesourceentity == null)
			return;
		if (immediatesourceentity instanceof GiantFireworkEntity) {
			if (world instanceof ServerLevel _level)
				_level.sendParticles(ParticleTypes.FIREWORK, x, y, z, 10, 0.2, 0.2, 0.2, 0);
			ProjectileDropProcedure.execute(immediatesourceentity);
		}
		if (immediatesourceentity instanceof ThunderArrowEntity) {
			if (world instanceof ServerLevel _level)
				_level.sendParticles((SimpleParticleType) (GoetyUniqueModParticleTypes.SOUL_TRAIL.get()), x, y, z, 1, (0.2 * immediatesourceentity.getLookAngle().x), (0.2 * immediatesourceentity.getLookAngle().y),
						(0.2 * immediatesourceentity.getLookAngle().z), 0);
		}
		if (immediatesourceentity instanceof VoidArrowEntity) {
			if (world instanceof ServerLevel _level)
				_level.sendParticles((SimpleParticleType) (GoetyUniqueModParticleTypes.VOID_ARROW_PARTICLE.get()), x, y, z, 1, (0.2 * immediatesourceentity.getLookAngle().x), (0.2 * immediatesourceentity.getLookAngle().y),
						(0.2 * immediatesourceentity.getLookAngle().z), 0);
		}
	}
}