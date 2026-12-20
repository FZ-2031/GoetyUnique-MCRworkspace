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
import net.minecraft.world.entity.EntityType;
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
		double shots = 0;
		if (entity.getType().is(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.parse("minecraft:arrows")))) {
			if (entity instanceof net.minecraft.world.entity.projectile.Projectile) {
				launcher = entity instanceof net.minecraft.world.entity.projectile.Projectile _proj ? (_proj.getOwner() instanceof LivingEntity _arrowShooter ? _arrowShooter : null) : null;
				if (launcher != null) {
					if (!(ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString()).equals("goety:void_shock_bomb")) {
						if ((launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.CALL_OF_THE_VOID.get()) {
							shots = (launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrCreateTag().getDouble("ShotsToTrigger");
							if (shots >= 1) {
								(launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrCreateTag().putDouble("ShotsToTrigger", (shots - 1));
							} else {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:item.call_of_the_void.fuse_shot")), SoundSource.NEUTRAL, 1, 1);
									} else {
										_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:item.call_of_the_void.fuse_shot")), SoundSource.NEUTRAL, 1, 1, false);
									}
								}
								if (world instanceof Level _level && !_level.isClientSide()) {
									EntityType<?> _bombType = ForgeRegistries.ENTITY_TYPES.getValue(ResourceLocation.parse("goety:void_shock_bomb"));
									if (_bombType != null) {
										Entity _bomb = _bombType.create(_level);
										if (_bomb != null) {
											_bomb.moveTo(x, y, z, entity.getYRot(), entity.getXRot());
											_bomb.setDeltaMovement(entity.getDeltaMovement());
											if (_bomb instanceof net.minecraft.world.entity.projectile.Projectile _proj) {
												_proj.setOwner(launcher);
												try {
													java.lang.reflect.Method _m1 = _bomb.getClass().getMethod("setOwnerId", java.util.UUID.class);
													_m1.invoke(_bomb, launcher.getUUID());
													java.lang.reflect.Method _m2 = _bomb.getClass().getMethod("setOwnerClientId", int.class);
													_m2.invoke(_bomb, launcher.getId());
												} catch (Exception _e) {
												}
											}
											_level.addFreshEntity(_bomb);
										}
									}
								}
								(launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrCreateTag().putDouble("ShotsToTrigger",
										(5 - Math.min(3, (launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()))));
								if (event != null && event.isCancelable()) {
									event.setCanceled(true);
								} else if (event != null && event.hasResult()) {
									event.setResult(Event.Result.DENY);
								}
								return;
							}
						} else if ((launcher instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.CALL_OF_THE_VOID.get()
								&& ((launcher instanceof LivingEntity _mainhand ? (_mainhand.getMainHandItem().getUseDuration() == 0 || _mainhand.getMainHandItem().isEdible()) : false)
										|| launcher instanceof Player _plrCldCheck16 && _plrCldCheck16.getCooldowns().isOnCooldown((launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()))) {
							shots = (launcher instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrCreateTag().getDouble("ShotsToTrigger");
							if (shots >= 1) {
								(launcher instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrCreateTag().putDouble("ShotsToTrigger", (shots - 1));
							} else {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:item.call_of_the_void.fuse_shot")), SoundSource.NEUTRAL, 1, 1);
									} else {
										_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:item.call_of_the_void.fuse_shot")), SoundSource.NEUTRAL, 1, 1, false);
									}
								}
								if (world instanceof Level _level && !_level.isClientSide()) {
									EntityType<?> _bombType = ForgeRegistries.ENTITY_TYPES.getValue(ResourceLocation.parse("goety:void_shock_bomb"));
									if (_bombType != null) {
										Entity _bomb = _bombType.create(_level);
										if (_bomb != null) {
											_bomb.moveTo(x, y, z, entity.getYRot(), entity.getXRot());
											_bomb.setDeltaMovement(entity.getDeltaMovement());
											if (_bomb instanceof net.minecraft.world.entity.projectile.Projectile _proj) {
												_proj.setOwner(launcher);
												try {
													java.lang.reflect.Method _m1 = _bomb.getClass().getMethod("setOwnerId", java.util.UUID.class);
													_m1.invoke(_bomb, launcher.getUUID());
													java.lang.reflect.Method _m2 = _bomb.getClass().getMethod("setOwnerClientId", int.class);
													_m2.invoke(_bomb, launcher.getId());
												} catch (Exception _e) {
												}
											}
											_level.addFreshEntity(_bomb);
										}
									}
								}
								(launcher instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrCreateTag().putDouble("ShotsToTrigger",
										(5 - Math.min(3, (launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()))));
								if (event != null && event.isCancelable()) {
									event.setCanceled(true);
								} else if (event != null && event.hasResult()) {
									event.setResult(Event.Result.DENY);
								}
								return;
							}
						}
					}
					if ((entity instanceof Projectile _projEnt ? _projEnt.getDeltaMovement().length() : 0) >= 2.9 || !(launcher instanceof Player)) {
						if (launcher instanceof LivingEntity _livEnt28 && _livEnt28.hasEffect(GoetyUniqueModMobEffects.OVERCHARGE.get())) {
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
										|| launcher instanceof Player _plrCldCheck46 && _plrCldCheck46.getCooldowns().isOnCooldown((launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()))) {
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
							&& !(launcher instanceof Player _plrCldCheck55 && _plrCldCheck55.getCooldowns().isOnCooldown((launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()))) {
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