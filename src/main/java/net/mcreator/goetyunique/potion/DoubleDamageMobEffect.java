package net.mcreator.goetyunique.potion;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

public class DoubleDamageMobEffect extends MobEffect {
	public DoubleDamageMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -3394561);
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}
}