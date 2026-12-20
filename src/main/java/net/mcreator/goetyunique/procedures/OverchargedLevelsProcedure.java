package net.mcreator.goetyunique.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingEvent;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.goetyunique.init.GoetyUniqueModMobEffects;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class OverchargedLevelsProcedure {
	@SubscribeEvent
	public static void onEntityTick(LivingEvent.LivingTickEvent event) {
		execute(event, event.getEntity());
	}

	public static double execute(Entity entity) {
		return execute(null, entity);
	}

	private static double execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return 0;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(GoetyUniqueModMobEffects.OVERCHARGE.get())) {
			if ((entity instanceof LivingEntity _entUseTicks1 ? _entUseTicks1.getTicksUsingItem() : 0) > 0 && (entity instanceof LivingEntity _entUseItem2 ? _entUseItem2.getUseItem() : ItemStack.EMPTY).getItem() instanceof BowItem) {
				entity.getPersistentData().putDouble("overchargelevels",
						Math.min((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(GoetyUniqueModMobEffects.OVERCHARGE.get()) ? _livEnt.getEffect(GoetyUniqueModMobEffects.OVERCHARGE.get()).getAmplifier() : 0) + 1,
								(entity instanceof LivingEntity _entUseTicks5 ? _entUseTicks5.getTicksUsingItem() : 0) / 20d));
			}
		}
		return entity.getPersistentData().getDouble("overchargelevels");
	}
}