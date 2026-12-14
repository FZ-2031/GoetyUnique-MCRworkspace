package net.mcreator.goetyunique.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.goetyunique.procedures.EchoStrokeEffectProcedure;

public class EchoStrokeMobEffect extends MobEffect {
	public EchoStrokeMobEffect() {
		super(MobEffectCategory.HARMFUL, -3394561);
	}

	@Override
	public void applyEffectTick(LivingEntity entity, int amplifier) {
		EchoStrokeEffectProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}
}