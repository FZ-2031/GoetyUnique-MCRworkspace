package net.mcreator.goetyunique.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.items.ItemHandlerHelper;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import net.mcreator.goetyunique.init.GoetyUniqueModMenus;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;
import net.mcreator.goetyunique.QuiverRepairRecipes;

public class FletchingTableButtonProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double cost = 0;
		boolean brewok = false;
		ItemStack quiver = ItemStack.EMPTY;
		ItemStack left = ItemStack.EMPTY;
		ItemStack right = ItemStack.EMPTY;
		ItemStack arrow = ItemStack.EMPTY;
		quiver = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu0 ? _menu0.getSlots().get(1).getItem() : ItemStack.EMPTY).copy();
		left = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu1 ? _menu1.getSlots().get(0).getItem() : ItemStack.EMPTY).copy();
		right = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu2 ? _menu2.getSlots().get(2).getItem() : ItemStack.EMPTY).copy();
		brewok = false;
		if ((quiver.getItem() == Items.ARROW || quiver.getItem() == Items.TIPPED_ARROW) && (ForgeRegistries.ITEMS.getKey(right.getItem()).toString()).equals("goety:mystic_core")) {
			brewok = false;
			com.Polarice3.Goety.common.effects.brew.BrewEffect _brew = com.Polarice3.Goety.common.effects.brew.BrewEffects.INSTANCE.getEffectFromCatalyst(left.getItem());
			if (_brew instanceof com.Polarice3.Goety.common.effects.brew.PotionBrewEffect) {
				brewok = true;
			}
			if (_brew == null) {
				for (com.Polarice3.Goety.common.crafting.BrewingRecipe _r : ((Level) world).getRecipeManager().getAllRecipesFor(com.Polarice3.Goety.common.crafting.ModRecipeSerializer.BREWING_TYPE.get())) {
					if (_r.getInput().test(left)) {
						brewok = true;
						break;
					}
				}
			}
			cost = Math.min(left.getCount(), Math.ceil(quiver.getCount() / 2d));
			if (cost > 0 && brewok) {
				if (entity instanceof Player _player) {
					ItemStack _setstack = quiver.copy();
					_setstack.setCount((int) Math.max(0, quiver.getCount() - 2 * cost));
					ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
				}
				(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu10 ? _menu10.getSlots().get(0).getItem() : ItemStack.EMPTY).shrink((int) cost);
				(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu12 ? _menu12.getSlots().get(2).getItem() : ItemStack.EMPTY).shrink(1);
				if (quiver.getItem() == Items.ARROW) {
					if (entity instanceof Player _player && _player.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu) {
						ItemStack _setstack = new ItemStack(Items.TIPPED_ARROW).copy();
						_setstack.setCount((int) Math.min(quiver.getCount(), 2 * cost));
						_menu.getSlots().get(1).set(_setstack);
						_player.containerMenu.broadcastChanges();
					}
				} else {
					if (entity instanceof Player _player && _player.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu) {
						ItemStack _setstack = quiver.copy();
						_setstack.setCount((int) Math.min(quiver.getCount(), 2 * cost));
						_menu.getSlots().get(1).set(_setstack);
						_player.containerMenu.broadcastChanges();
					}
				}
				arrow = (entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu19 ? _menu19.getSlots().get(1).getItem() : ItemStack.EMPTY).copy();
				if (arrow != null && !arrow.isEmpty() && left != null) {
					net.minecraft.world.effect.MobEffect _eff = null;
					int _dur = 0;
					com.Polarice3.Goety.common.effects.brew.BrewEffect _brew2 = com.Polarice3.Goety.common.effects.brew.BrewEffects.INSTANCE.getEffectFromCatalyst(left.getItem());
					if (_brew2 instanceof com.Polarice3.Goety.common.effects.brew.PotionBrewEffect) {
						com.Polarice3.Goety.common.effects.brew.PotionBrewEffect _pb = (com.Polarice3.Goety.common.effects.brew.PotionBrewEffect) _brew2;
						_eff = _pb.mobEffect;
						_dur = _brew2.duration;
					}
					if (_eff == null) {
						for (com.Polarice3.Goety.common.crafting.BrewingRecipe _r : ((Level) world).getRecipeManager().getAllRecipesFor(com.Polarice3.Goety.common.crafting.ModRecipeSerializer.BREWING_TYPE.get())) {
							if (_r.getInput().test(left)) {
								_eff = _r.output;
								_dur = _r.duration;
								break;
							}
						}
					}
					if (_eff != null) {
						java.util.List<net.minecraft.world.effect.MobEffectInstance> _list = net.minecraft.world.item.alchemy.PotionUtils.getCustomEffects(arrow);
						boolean _dup = false;
						for (net.minecraft.world.effect.MobEffectInstance _e : _list) {
							if (_e.getEffect() == _eff) {
								_dup = true;
								break;
							}
						}
						if (!_dup) {
							_list.add(new net.minecraft.world.effect.MobEffectInstance(_eff, _dur));
							net.minecraft.world.item.alchemy.PotionUtils.setCustomEffects(arrow, _list);
						}
					}
				}
				if (entity instanceof Player _player && _player.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu) {
					ItemStack _setstack = arrow.copy();
					_setstack.setCount(arrow.getCount());
					_menu.getSlots().get(1).set(_setstack);
					_player.containerMenu.broadcastChanges();
				}
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.villager.work_fletcher")), SoundSource.NEUTRAL, 1, 1);
					} else {
						_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.villager.work_fletcher")), SoundSource.NEUTRAL, 1, 1, false);
					}
				}
			}
		} else {
			if (quiver.getItem() == Items.TIPPED_ARROW && (ForgeRegistries.ITEMS.getKey(right.getItem()).toString()).equals("goety:philosophers_stone") && !net.minecraft.world.item.alchemy.PotionUtils.getCustomEffects(quiver).isEmpty()) {
				cost = Math.min(left.getCount(), quiver.getCount());
				if (left.getItem() == Items.GLOWSTONE_DUST && net.minecraft.world.item.alchemy.PotionUtils.getCustomEffects(quiver).stream().anyMatch(_e -> _e.getAmplifier() < 3)) {
					if (entity instanceof Player _player) {
						ItemStack _setstack = quiver.copy();
						_setstack.setCount((int) Math.max(0, quiver.getCount() - cost));
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
					(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu30 ? _menu30.getSlots().get(0).getItem() : ItemStack.EMPTY).shrink((int) Math.ceil(cost / 4));
					if (entity instanceof Player _player && _player.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu) {
						ItemStack stack = _menu.getSlots().get(2).getItem();
						if (stack != null) {
							if (stack.hurt(1, RandomSource.create(), null)) {
								stack.shrink(1);
								stack.setDamageValue(0);
							}
							_player.containerMenu.broadcastChanges();
						}
					}
					if (entity instanceof Player _player && _player.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu) {
						ItemStack _setstack = quiver.copy();
						_setstack.setCount((int) cost);
						_menu.getSlots().get(1).set(_setstack);
						_player.containerMenu.broadcastChanges();
					}
					if (entity instanceof Player _plr && _plr.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu) {
						ItemStack _stk = _menu.getSlots().get(1).getItem();
						java.util.List<net.minecraft.world.effect.MobEffectInstance> _list = net.minecraft.world.item.alchemy.PotionUtils.getCustomEffects(_stk);
						boolean _chg = false;
						for (int _i = 0; _i < _list.size(); _i++) {
							net.minecraft.world.effect.MobEffectInstance _old = _list.get(_i);
							int _amp = Math.min(3, _old.getAmplifier() + 1);
							if (_amp != _old.getAmplifier()) {
								_list.set(_i, new net.minecraft.world.effect.MobEffectInstance(_old.getEffect(), _old.getDuration(), _amp, _old.isAmbient(), _old.isVisible(), _old.showIcon()));
								_chg = true;
							}
						}
						if (_chg) {
							net.minecraft.world.item.alchemy.PotionUtils.setCustomEffects(_stk, _list);
							_plr.containerMenu.broadcastChanges();
						}
					}
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.villager.work_fletcher")), SoundSource.NEUTRAL, 1, 1);
						} else {
							_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.villager.work_fletcher")), SoundSource.NEUTRAL, 1, 1, false);
						}
					}
				} else if (left.getItem() == Items.REDSTONE && net.minecraft.world.item.alchemy.PotionUtils.getCustomEffects(quiver).stream().anyMatch(_e -> _e.getDuration() < 9600)) {
					(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu36 ? _menu36.getSlots().get(0).getItem() : ItemStack.EMPTY).shrink((int) (cost / 4));
					if (entity instanceof Player _player) {
						ItemStack _setstack = quiver.copy();
						_setstack.setCount((int) Math.max(0, quiver.getCount() - cost));
						ItemHandlerHelper.giveItemToPlayer(_player, _setstack);
					}
					if (entity instanceof Player _player && _player.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu) {
						ItemStack stack = _menu.getSlots().get(2).getItem();
						if (stack != null) {
							if (stack.hurt(1, RandomSource.create(), null)) {
								stack.shrink(1);
								stack.setDamageValue(0);
							}
							_player.containerMenu.broadcastChanges();
						}
					}
					if (entity instanceof Player _player && _player.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu) {
						ItemStack _setstack = quiver.copy();
						_setstack.setCount((int) cost);
						_menu.getSlots().get(1).set(_setstack);
						_player.containerMenu.broadcastChanges();
					}
					if (entity instanceof Player _plr && _plr.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu) {
						ItemStack _stk = _menu.getSlots().get(1).getItem();
						java.util.List<net.minecraft.world.effect.MobEffectInstance> _list = net.minecraft.world.item.alchemy.PotionUtils.getCustomEffects(_stk);
						boolean _chg = false;
						for (int _i = 0; _i < _list.size(); _i++) {
							net.minecraft.world.effect.MobEffectInstance _old = _list.get(_i);
							int _dur = Math.min(9600, _old.getDuration() * 2);
							if (_dur != _old.getDuration()) {
								_list.set(_i, new net.minecraft.world.effect.MobEffectInstance(_old.getEffect(), _dur, _old.getAmplifier(), _old.isAmbient(), _old.isVisible(), _old.showIcon()));
								_chg = true;
							}
						}
						if (_chg) {
							net.minecraft.world.item.alchemy.PotionUtils.setCustomEffects(_stk, _list);
							_plr.containerMenu.broadcastChanges();
						}
					}
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.villager.work_fletcher")), SoundSource.NEUTRAL, 1, 1);
						} else {
							_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.villager.work_fletcher")), SoundSource.NEUTRAL, 1, 1, false);
						}
					}
				}
			} else {
				if (QuiverRepairRecipes.matchStacked(world, quiver, left) && QuiverRepairRecipes.matchSingle(world, quiver, right)) {
					if (quiver.isDamageableItem() && quiver.isDamaged()) {
						cost = Math.min(left.getCount(), quiver.getDamageValue());
						if (cost > 0) {
							(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu47 ? _menu47.getSlots().get(0).getItem() : ItemStack.EMPTY).shrink((int) cost);
							(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu49 ? _menu49.getSlots().get(2).getItem() : ItemStack.EMPTY).shrink(1);
							(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu52 ? _menu52.getSlots().get(1).getItem() : ItemStack.EMPTY)
									.setDamageValue((int) (quiver.getDamageValue() - cost));
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.villager.work_fletcher")), SoundSource.NEUTRAL, 1, 1);
								} else {
									_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.villager.work_fletcher")), SoundSource.NEUTRAL, 1, 1, false);
								}
							}
						}
					} else {
						if (quiver.is(ItemTags.create(ResourceLocation.parse("goety_unique:quivers")))) {
							cost = Math.min(left.getCount(), 16 * (1 + quiver.getEnchantmentLevel(GoetyUniqueModEnchantments.CAPACITY.get())) - quiver.getOrCreateTag().getDouble("arrows"));
							if (cost > 0) {
								(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu59 ? _menu59.getSlots().get(0).getItem() : ItemStack.EMPTY).shrink((int) cost);
								(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu61 ? _menu61.getSlots().get(2).getItem() : ItemStack.EMPTY).shrink(1);
								(entity instanceof Player _plrSlotItem && _plrSlotItem.containerMenu instanceof GoetyUniqueModMenus.MenuAccessor _menu64 ? _menu64.getSlots().get(1).getItem() : ItemStack.EMPTY).getOrCreateTag().putDouble("arrows",
										(quiver.getOrCreateTag().getDouble("arrows") + cost));
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(x, y, z), ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.villager.work_fletcher")), SoundSource.NEUTRAL, 1, 1);
									} else {
										_level.playLocalSound(x, y, z, ForgeRegistries.SOUND_EVENTS.getValue(ResourceLocation.parse("entity.villager.work_fletcher")), SoundSource.NEUTRAL, 1, 1, false);
									}
								}
							}
						}
					}
				}
			}
		}
	}
}