package net.mcreator.goetyunique.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class ArrowDamageFromCloseRangerProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingHurtEvent event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getSource(), event.getEntity(), event.getSource().getEntity());
		}
	}

	public static void execute(DamageSource damagesource, Entity entity, Entity sourceentity) {
		execute(null, damagesource, entity, sourceentity);
	}

	private static void execute(@Nullable Event event, DamageSource damagesource, Entity entity, Entity sourceentity) {
		if (damagesource == null || entity == null || sourceentity == null)
			return;
		Entity projectile = null;
		double distance = 0;
		double damage = 0;
		double sourcedamage = 0;
		double time = 0;
		if (damagesource.is(DamageTypes.ARROW) || damagesource.is(DamageTypes.MOB_PROJECTILE)) {
			if (sourceentity != null) {
				if (damagesource.getDirectEntity() != null) {
					if ((damagesource.getDirectEntity()).getType().is(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.parse("minecraft:arrows")))) {
						projectile = damagesource.getDirectEntity();
						if (projectile.getPersistentData().getBoolean("CloseRanger")) {
							distance = Math.sqrt(Math.pow(entity.getZ() - sourceentity.getZ(), 2) + Math.pow(entity.getX() - sourceentity.getX(), 2) + Math.pow(entity.getY() - sourceentity.getY(), 2));
							if (distance <= 8 + 2 * projectile.getPersistentData().getDouble("crlevels")) {
								sourcedamage = ((LivingHurtEvent) event).getAmount();
								damage = 2 * sourcedamage
										+ (sourceentity instanceof LivingEntity _livingEntity14 && _livingEntity14.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity14.getAttribute(Attributes.ATTACK_DAMAGE).getValue() : 0)
										- (sourceentity instanceof LivingEntity _livingEntity15 && _livingEntity15.getAttributes().hasAttribute(Attributes.ATTACK_DAMAGE) ? _livingEntity15.getAttribute(Attributes.ATTACK_DAMAGE).getBaseValue() : 0);
								time = 100 + 20 * projectile.getPersistentData().getDouble("crlevels");
								((LivingHurtEvent) event).setAmount((float) damage);
								if (entity instanceof net.minecraft.world.entity.LivingEntity _living) {
									net.minecraft.world.effect.MobEffect _busted = net.minecraftforge.registries.ForgeRegistries.MOB_EFFECTS.getValue(new net.minecraft.resources.ResourceLocation("goety", "busted"));
									if (_busted != null) {
										_living.addEffect(new net.minecraft.world.effect.MobEffectInstance(_busted, (int) Math.max(0, time), 0));
									}
								}
							}
						}
					}
				} else {
					return;
				}
			} else {
				return;
			}
		} else {
			return;
		}
	}
}