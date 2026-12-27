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
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.TagKey;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.init.GoetyUniqueModMobEffects;
import net.mcreator.goetyunique.init.GoetyUniqueModItems;
import net.mcreator.goetyunique.init.GoetyUniqueModEntities;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;
import net.mcreator.goetyunique.entity.GiantFireworkEntity;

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
		if (entity.getType().is(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.parse("minecraft:arrows"))) || entity instanceof FireworkRocketEntity) {
			if (entity instanceof net.minecraft.world.entity.projectile.Projectile) {
				launcher = entity instanceof net.minecraft.world.entity.projectile.Projectile _proj ? (_proj.getOwner() instanceof LivingEntity _arrowShooter ? _arrowShooter : null) : null;
				if (launcher != null) {
					if (!(ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString()).equals("goety:void_shock_bomb")) {
						if (entity instanceof FireworkRocketEntity) {
							if (!entity.getPersistentData().getBoolean("goetyunique_barrage")
									&& (launcher instanceof LivingEntity _entGetArmor ? _entGetArmor.getItemBySlot(EquipmentSlot.HEAD) : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.MYSTERY_BANNER.get()) {
								if (world instanceof ServerLevel projectileLevel) {
									Projectile _entityToSpawn = initArrowProjectile(createArrowWeaponItemStack(new GiantFireworkEntity(GoetyUniqueModEntities.GIANT_FIREWORK.get(), 0, 0, 0, projectileLevel), 1, (byte) 0), launcher, 0, true, false,
											false, AbstractArrow.Pickup.DISALLOWED);
									_entityToSpawn.setPos(x, y, z);
									_entityToSpawn.shoot((entity.getDeltaMovement().x()), (entity.getDeltaMovement().y()), (entity.getDeltaMovement().z()), 2, 0);
									projectileLevel.addFreshEntity(_entityToSpawn);
								}
								if (event != null && event.isCancelable()) {
									event.setCanceled(true);
								} else if (event != null && event.hasResult()) {
									event.setResult(Event.Result.DENY);
								}
								return;
							}
						}
						if ((launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.CALL_OF_THE_VOID.get()) {
							shots = (launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrCreateTag().getDouble("FusedShots");
							if (shots < 5 - Math.min(3, (launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()))) {
								(launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrCreateTag().putDouble("FusedShots", (shots + 1));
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
										// ---------- 第一发：始终发射 ----------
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
										// ---------- 条件：副手是 Goety 法杖(IWand)且法术类型为 void ----------
										boolean _extra = false;
										if (launcher instanceof LivingEntity _living) {
											ItemStack _offhand = _living.getOffhandItem();
											java.util.ArrayDeque<Class<?>> _queue = new java.util.ArrayDeque<>();
											_queue.add(_offhand.getItem().getClass());
											Class<?> _wandIf = null;
											while (!_queue.isEmpty() && _wandIf == null) {
												Class<?> _c = _queue.poll();
												if ("com.Polarice3.Goety.api.items.magic.IWand".equals(_c.getName())) {
													_wandIf = _c;
												} else {
													if (_c.getSuperclass() != null)
														_queue.add(_c.getSuperclass());
													for (Class<?> _i : _c.getInterfaces())
														_queue.add(_i);
												}
											}
											if (_wandIf != null) {
												try {
													Object _type = _wandIf.getMethod("getSpellType").invoke(_offhand.getItem());
													String _name;
													try {
														_name = (String) _type.getClass().getMethod("getBaseName").invoke(_type);
													} catch (Exception _e2) {
														_name = ((Enum<?>) _type).name();
													}
													_extra = "void".equalsIgnoreCase(_name);
												} catch (Exception _e) {
													_extra = false;
												}
											}
										}
										// ---------- 额外两发：暮色森林上/下箭关系（同点、垂直速度 ±0.15）----------
										if (_extra) {
											Vec3 _base = entity.getDeltaMovement();
											for (int j = -1; j <= 1; j += 2) {
												Entity _bomb2 = _bombType.create(_level);
												if (_bomb2 != null) {
													_bomb2.moveTo(x, y, z, entity.getYRot(), entity.getXRot());
													_bomb2.setDeltaMovement(_base.add(0.0D, 0.0075D * 20.0D * j, 0.0D));
													if (_bomb2 instanceof net.minecraft.world.entity.projectile.Projectile _proj2) {
														_proj2.setOwner(launcher);
														try {
															java.lang.reflect.Method _m1 = _bomb2.getClass().getMethod("setOwnerId", java.util.UUID.class);
															_m1.invoke(_bomb2, launcher.getUUID());
															java.lang.reflect.Method _m2 = _bomb2.getClass().getMethod("setOwnerClientId", int.class);
															_m2.invoke(_bomb2, launcher.getId());
														} catch (Exception _e) {
														}
													}
													_level.addFreshEntity(_bomb2);
												}
											}
										}
									}
								}
								(launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getOrCreateTag().putDouble("FusedShots", 0);
								if (event != null && event.isCancelable()) {
									event.setCanceled(true);
								} else if (event != null && event.hasResult()) {
									event.setResult(Event.Result.DENY);
								}
								return;
							}
						} else if ((launcher instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.CALL_OF_THE_VOID.get()
								&& ((launcher instanceof LivingEntity _mainhand ? (_mainhand.getMainHandItem().getUseDuration() == 0 || _mainhand.getMainHandItem().isEdible()) : false)
										|| launcher instanceof Player _plrCldCheck26 && _plrCldCheck26.getCooldowns().isOnCooldown((launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()))) {
							shots = (launcher instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrCreateTag().getDouble("FusedShots");
							if (shots < 5 - Math.min(3, (launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get()))) {
								(launcher instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrCreateTag().putDouble("FusedShots", (shots + 1));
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
								(launcher instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getOrCreateTag().putDouble("FusedShots", 0);
								if (event != null && event.isCancelable()) {
									event.setCanceled(true);
								} else if (event != null && event.hasResult()) {
									event.setResult(Event.Result.DENY);
								}
								return;
							}
						}
					}
					if ((entity instanceof Projectile _projEnt ? _projEnt.getDeltaMovement().length() : 0) >= 2.99 || !(launcher instanceof Player)) {
						if (launcher instanceof LivingEntity _livEnt38 && _livEnt38.hasEffect(GoetyUniqueModMobEffects.OVERCHARGE.get())) {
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
							entity.setDeltaMovement(new Vec3((entity.getDeltaMovement().x() * 1.6), (entity.getDeltaMovement().y() * 1.6), (entity.getDeltaMovement().z() * 1.6)));
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:item.powerbow.shoot")), SoundSource.NEUTRAL, 1, 1);
								} else {
									_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("goety_unique:item.powerbow.shoot")), SoundSource.NEUTRAL, 1, 1, false);
								}
							}
						} else if ((launcher instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == GoetyUniqueModItems.POWER_BOW.get()
								&& ((launcher instanceof LivingEntity _mainhand ? (_mainhand.getMainHandItem().getUseDuration() == 0 || _mainhand.getMainHandItem().isEdible()) : false)
										|| launcher instanceof Player _plrCldCheck56 && _plrCldCheck56.getCooldowns().isOnCooldown((launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()))) {
							entity.setDeltaMovement(new Vec3((entity.getDeltaMovement().x() * 1.6), (entity.getDeltaMovement().y() * 1.6), (entity.getDeltaMovement().z() * 1.6)));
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
							&& !(launcher instanceof Player _plrCldCheck65 && _plrCldCheck65.getCooldowns().isOnCooldown((launcher instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem()))) {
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

	private static AbstractArrow initArrowProjectile(AbstractArrow entityToSpawn, Entity shooter, float damage, boolean silent, boolean fire, boolean particles, AbstractArrow.Pickup pickup) {
		entityToSpawn.setOwner(shooter);
		entityToSpawn.setBaseDamage(damage);
		if (silent)
			entityToSpawn.setSilent(true);
		if (fire)
			entityToSpawn.setSecondsOnFire(100);
		if (particles)
			entityToSpawn.setCritArrow(true);
		entityToSpawn.pickup = pickup;
		return entityToSpawn;
	}

	private static AbstractArrow createArrowWeaponItemStack(AbstractArrow entityToSpawn, int knockback, byte piercing) {
		if (knockback > 0)
			entityToSpawn.setKnockback(knockback);
		if (piercing > 0)
			entityToSpawn.setPierceLevel(piercing);
		return entityToSpawn;
	}
}