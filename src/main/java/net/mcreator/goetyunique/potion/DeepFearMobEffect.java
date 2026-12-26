package net.mcreator.goetyunique.potion;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

public class DeepFearMobEffect extends MobEffect {
	public DeepFearMobEffect() {
		super(MobEffectCategory.HARMFUL, -6750157);
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}
}