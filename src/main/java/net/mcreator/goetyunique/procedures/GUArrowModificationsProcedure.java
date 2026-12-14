package net.mcreator.goetyunique.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.TagKey;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.init.GoetyUniqueModMobEffects;
import net.mcreator.goetyunique.init.GoetyUniqueModItems;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class GUArrowModificationsProcedure {
	@SubscribeEvent
	public static void onEntitySpawned(EntityJoinLevelEvent event) {
		execute(event, event.getLevel(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		Entity launcher = null;
		double overchargelevels = 0;
		if (entity.getType().is(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.parse("minecraft:arrows")))) {
			if (entity instanceof net.minecraft.world.entity.projectile.Projectile) {
				launcher = entity instanceof net.minecraft.world.entity.projectile.Projectile _proj ? (_proj.getOwner() instanceof LivingEntity _arrowShooter ? _arrowShooter : null) : null;
				if (launcher != null) {
					if ((entity instanceof Projectile _projEnt ? _projEnt.getDeltaMovement().length() : 0) >= 2.9 || !(launcher instanceof Player)) {
						if (launcher instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(GoetyUniqueModMobEffects.OVERCHARGE.get())) {
							overchargelevels = Math.max(1, launcher.getPersistentData().getDouble("overchargelevels"));
							entity.setDeltaMovement(new Vec3((entity.getDeltaMovement().x() * overchargelevels), (entity.getDeltaMovement().y() * overchargelevels), (entity.getDeltaMovement().z() * overchargelevels)));
							launcher.getPersistentData().putDouble("overchargelevels", 0);
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:item.eiltepowerbow.shoot")), SoundSource.NEUTRAL, 1, 1);
								} else {
									_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:item.eiltepowerbow.shoot")), SoundSource.NEUTRAL, 1, 1, false);
								}
							}
						}
						if ((launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.POWER_BOW.get()) {
							entity.setDeltaMovement(new Vec3((entity.getDeltaMovement().x() * 2), (entity.getDeltaMovement().y() * 2), (entity.getDeltaMovement().z() * 2)));
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:item.powerbow.shoot")), SoundSource.NEUTRAL, 1, 1);
								} else {
									_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:item.powerbow.shoot")), SoundSource.NEUTRAL, 1, 1, false);
								}
							}
						} else if ((launcher instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.POWER_BOW.get()
								&& ((launcher instanceof LivingEntity _mainhand ? (_mainhand.getMainHandItem().getUseDuration() == 0 || _mainhand.getMainHandItem().isEdible()) : false)
										|| launcher instanceof Player _plrCldCheck21 && _plrCldCheck21.getCooldowns().isOnCooldown((launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()))) {
							entity.setDeltaMovement(new Vec3((entity.getDeltaMovement().x() * 2), (entity.getDeltaMovement().y() * 2), (entity.getDeltaMovement().z() * 2)));
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:item.powerbow.shoot")), SoundSource.NEUTRAL, 1, 1);
								} else {
									_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:item.powerbow.shoot")), SoundSource.NEUTRAL, 1, 1, false);
								}
							}
						}
					}
					if ((launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.CLOSE_RANGER.get()
							&& !(launcher instanceof Player _plrCldCheck30 && _plrCldCheck30.getCooldowns().isOnCooldown((launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()))) {
						entity.getPersistentData().putDouble("crlevels", ((launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get())));
						entity.getPersistentData().putBoolean("CloseRanger", true);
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