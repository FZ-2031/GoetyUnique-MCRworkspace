package net.mcreator.goetyunique.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.SimpleParticleType;

import net.mcreator.goetyunique.init.GoetyUniqueModParticleTypes;
import net.mcreator.goetyunique.init.GoetyUniqueModMobEffects;

public class EchoStrokeEffectProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double n = 0;
		n = Math.abs(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(GoetyUniqueModMobEffects.ECHO_STROKE.get()) ? _livEnt.getEffect(GoetyUniqueModMobEffects.ECHO_STROKE.get()).getDuration() : 0);
		if ((n + 3) % 30 == 0) {
			if (world instanceof ServerLevel _level)
				_level.sendParticles((SimpleParticleType) (GoetyUniqueModParticleTypes.ECHO_STRIKE.get()), x, (y + entity.getBbHeight() * 0.5), z, 1, 0, 0, 0, 0);
		}
		if (n % 30 == 0) {
			if (entity instanceof Mob _mobEnt3 && _mobEnt3.isAggressive() && (entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) instanceof LivingEntity _livingEntity5
					&& _livingEntity5.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE)) {
				entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.MOB_ATTACK), (entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null)),
						(float) (((entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) instanceof LivingEntity _livingEntity7 && _livingEntity7.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE)
								? _livingEntity7.getAttribute(Attributes.ATTACK_DAMAGE).getValue()
								: 0) * (1 + 0.1 * (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(GoetyUniqueModMobEffects.ECHO_STROKE.get()) ? _livEnt.getEffect(GoetyUniqueModMobEffects.ECHO_STROKE.get()).getAmplifier() : 0))));
			} else {
				entity.hurt(new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.MOB_ATTACK)),
						(float) (10 * (1 + 0.1 * (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(GoetyUniqueModMobEffects.ECHO_STROKE.get()) ? _livEnt.getEffect(GoetyUniqueModMobEffects.ECHO_STROKE.get()).getAmplifier() : 0))));
			}
		}
	}
}