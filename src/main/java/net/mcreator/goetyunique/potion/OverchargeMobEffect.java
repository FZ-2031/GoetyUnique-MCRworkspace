package net.mcreator.goetyunique.potion;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

public class OverchargeMobEffect extends MobEffect {
	public OverchargeMobEffect() {
		super(MobEffectCategory.NEUTRAL, -256);
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}
}