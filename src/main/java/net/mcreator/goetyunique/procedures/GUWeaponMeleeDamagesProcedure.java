package net.mcreator.goetyunique.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

import net.mcreator.goetyunique.init.GoetyUniqueModMobEffects;
import net.mcreator.goetyunique.init.GoetyUniqueModItems;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class GUWeaponMeleeDamagesProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingHurtEvent event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getSource(), event.getEntity(), event.getSource().getEntity());
		}
	}

	public static void execute(LevelAccessor world, DamageSource damagesource, Entity entity, Entity sourceentity) {
		execute(null, world, damagesource, entity, sourceentity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, DamageSource damagesource, Entity entity, Entity sourceentity) {
		if (damagesource == null || entity == null || sourceentity == null)
			return;
		Entity a = null;
		boolean found = false;
		double sx = 0;
		double sy = 0;
		double sz = 0;
		if (damagesource.is(TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.parse("goety:physical")))) {
			if (!(sourceentity == null)) {
				if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.SINISTER_SWORD.get()) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(GoetyUniqueModMobEffects.DEEP_FEAR.get(), 60, 0, false, true));
					if (entity instanceof LivingEntity && sourceentity instanceof LivingEntity) {
						LivingEntity _liv = (LivingEntity) entity;
						LivingEntity _src = (LivingEntity) sourceentity;
						net.minecraft.world.effect.MobEffect _phobia = net.minecraftforge.registries.ForgeRegistries.MOB_EFFECTS.getValue(new net.minecraft.resources.ResourceLocation("goety", "nyctophobia"));
						net.minecraft.world.item.enchantment.Enchantment _reinf = net.minecraftforge.registries.ForgeRegistries.ENCHANTMENTS.getValue(new net.minecraft.resources.ResourceLocation("goety_unique", "reinforcement"));
						if (_phobia != null) {
							int _amp = _reinf != null ? _src.getMainHandItem().getEnchantmentLevel(_reinf) : 0;
							_liv.addEffect(new net.minecraft.world.effect.MobEffectInstance(_phobia, 60, _amp, false, false, true));
						}
					}
					return;
				}
				if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.LULLABY_BLADE.get()) {
					if (entity instanceof Player) {
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(GoetyUniqueModMobEffects.HYPNOTISM.get(), 60,
									(sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()), false, true));
					} else {
						if (entity instanceof LivingEntity && sourceentity instanceof LivingEntity) {
							LivingEntity _liv = (LivingEntity) entity;
							LivingEntity _src = (LivingEntity) sourceentity;
							net.minecraft.world.effect.MobEffect _soulBurn = net.minecraftforge.registries.ForgeRegistries.MOB_EFFECTS.getValue(new net.minecraft.resources.ResourceLocation("goety", "soul_burn"));
							net.minecraft.world.item.enchantment.Enchantment _fireAspect = net.minecraftforge.registries.ForgeRegistries.ENCHANTMENTS.getValue(new net.minecraft.resources.ResourceLocation("minecraft", "fire_aspect"));
							net.minecraft.world.item.enchantment.Enchantment _reinf = net.minecraftforge.registries.ForgeRegistries.ENCHANTMENTS.getValue(new net.minecraft.resources.ResourceLocation("goety_unique", "reinforcement"));
							if (_soulBurn != null) {
								int _dur = (2 + (_fireAspect != null ? _src.getMainHandItem().getEnchantmentLevel(_fireAspect) : 0)) * 20;
								int _amp = _reinf != null ? _src.getMainHandItem().getEnchantmentLevel(_reinf) : 0;
								_liv.addEffect(new net.minecraft.world.effect.MobEffectInstance(_soulBurn, _dur, _amp, false, false, true));
							}
						}
					}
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