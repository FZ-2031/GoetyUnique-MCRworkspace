package net.mcreator.goetyunique.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.goetyunique.init.GoetyUniqueModMobEffects;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class DoubleDamageEffectProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingHurtEvent event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getSource().getEntity());
		}
	}

	public static void execute(Entity sourceentity) {
		execute(null, sourceentity);
	}

	private static void execute(@Nullable Event event, Entity sourceentity) {
		if (sourceentity == null)
			return;
		double times = 0;
		if (sourceentity != null) {
			if (sourceentity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(GoetyUniqueModMobEffects.DOUBLE_DAMAGE.get())) {
				times = 2 + 2 * (sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(GoetyUniqueModMobEffects.DOUBLE_DAMAGE.get()) ? _livEnt.getEffect(GoetyUniqueModMobEffects.DOUBLE_DAMAGE.get()).getAmplifier() : 0);
				if (event instanceof net.minecraftforge.event.entity.living.LivingHurtEvent _evt)
					_evt.setAmount(_evt.getAmount() * (float) times);
			} else {
				return;
			}
		} else {
			return;
		}
	}
}