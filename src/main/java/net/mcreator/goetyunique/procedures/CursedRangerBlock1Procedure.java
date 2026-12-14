package net.mcreator.goetyunique.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.tags.TagKey;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.init.GoetyUniqueModParticleTypes;
import net.mcreator.goetyunique.init.GoetyUniqueModItems;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class CursedRangerBlock1Procedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingHurtEvent event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getSource(), event.getEntity(), event.getSource().getEntity());
		}
	}

	public static void execute(LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity, Entity sourceentity) {
		execute(null, world, x, y, z, damagesource, entity, sourceentity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, DamageSource damagesource, Entity entity, Entity sourceentity) {
		if (damagesource == null || entity == null || sourceentity == null)
			return;
		double sx = 0;
		double sz = 0;
		double ex = 0;
		double ez = 0;
		double angle1 = 0;
		double angle2 = 0;
		double lx = 0;
		double lz = 0;
		ItemStack item = ItemStack.EMPTY;
		if ((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.CHEST) : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.CURSED_RANGER_CHESTPLATE.get()) {
			item = (entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.CHEST) : ItemStack.EMPTY).copy();
			if (item.getMaxDamage() - item.getDamageValue() > 1) {
				if (sourceentity != null) {
					if (damagesource.getDirectEntity() != null) {
						sx = (damagesource.getDirectEntity()).getX();
						sz = (damagesource.getDirectEntity()).getZ();
					} else {
						sx = sourceentity.getX();
						sz = sourceentity.getZ();
					}
					ex = entity.getX();
					ez = entity.getZ();
					angle1 = 60 - Math.min(3, item.getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get())) * 15;
					angle2 = 120 + Math.min(3, item.getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get())) * 15;
					lx = entity.getLookAngle().x;
					lz = entity.getLookAngle().z;
					if (Math.toDegrees(Math.atan2(lz * (sx - ex) - lx * (sz - ez), lx * (sx - ex) + lz * (sz - ez))) >= angle1 && Math.toDegrees(Math.atan2(lz * (sx - ex) - lx * (sz - ez), lx * (sx - ex) + lz * (sz - ez))) <= angle2) {
						if (entity instanceof LivingEntity _entity)
							_entity.swing(InteractionHand.OFF_HAND, true);
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("item.shield.block")), SoundSource.NEUTRAL, 1, 1);
							} else {
								_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("item.shield.block")), SoundSource.NEUTRAL, 1, 1, false);
							}
						}
						if (world instanceof ServerLevel _level)
							_level.sendParticles((SimpleParticleType) (GoetyUniqueModParticleTypes.BLOCKING.get()), x, (y + entity.getBbHeight() / 2d), z, 1, 0, 0, 0, 0);
						if (event instanceof net.minecraftforge.event.entity.living.LivingHurtEvent _evt)
							_evt.setCanceled(true);
						return;
					}
				}
				if ((ForgeRegistries.ITEMS.getKey((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.FEET) : ItemStack.EMPTY).getItem()).toString()).equals("goety:cursed_knight_boots")
						&& (ForgeRegistries.ITEMS.getKey((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.LEGS) : ItemStack.EMPTY).getItem()).toString()).equals("goety:cursed_knight_leggings")
						&& (ForgeRegistries.ITEMS.getKey((entity instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem()).toString()).equals("goety:cursed_knight_helmet")) {
					if (damagesource.is(TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.parse("minecraft:is_fire")))) {
						if (event instanceof net.minecraftforge.event.entity.living.LivingHurtEvent _evt)
							_evt.setAmount(_evt.getAmount() * 0.4F);
					}
					if (damagesource.is(TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.parse("minecraft:is_explosion")))) {
						if (event instanceof net.minecraftforge.event.entity.living.LivingHurtEvent _evt)
							_evt.setAmount(_evt.getAmount() * 0.4F);
					}
					if (damagesource.is(TagKey.create(Registries.DAMAGE_TYPE, ResourceLocation.parse("minecraft:witch_resistant_to")))) {
						if (event instanceof net.minecraftforge.event.entity.living.LivingHurtEvent _evt)
							_evt.setAmount(_evt.getAmount() * 0.4F);
					}
				}
			}
		} else {
			return;
		}
	}
}