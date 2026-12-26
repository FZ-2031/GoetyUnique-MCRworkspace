package net.mcreator.goetyunique.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingAttackEvent;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

import net.mcreator.goetyunique.init.GoetyUniqueModMobEffects;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class DeepFearDamageEffectProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingAttackEvent event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getSource(), event.getEntity());
		}
	}

	public static void execute(DamageSource damagesource, Entity entity) {
		execute(null, damagesource, entity);
	}

	private static void execute(@Nullable Event event, DamageSource damagesource, Entity entity) {
		if (damagesource == null || entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(GoetyUniqueModMobEffects.DEEP_FEAR.get())) {
			if (damagesource.is(TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.parse("minecraft:witch_resistant_to")))) {
				if (damagesource != null && damagesource.getMsgId().equals("goety.phobia")) {
					if (entity instanceof LivingEntity) {
						((LivingEntity) entity).invulnerableTime = 0;
					}
				}
			}
		} else {
			return;
		}
	}
}