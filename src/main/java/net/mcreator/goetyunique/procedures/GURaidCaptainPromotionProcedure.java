package net.mcreator.goetyunique.procedures;

import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.fml.ModList;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.monster.Vindicator;
import net.minecraft.world.entity.monster.Pillager;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionHand;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.registries.Registries;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.goetyunique.init.GoetyUniqueModItems;
import net.mcreator.goetyunique.GUConfig;

public class GURaidCaptainPromotionProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livingEntity1 && _livingEntity1.getAttributes().hasAttribute(Attributes.MAX_HEALTH))
			_livingEntity1.getAttribute(Attributes.MAX_HEALTH)
					.setBaseValue(((entity instanceof LivingEntity _livingEntity0 && _livingEntity0.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity0.getAttribute(Attributes.MAX_HEALTH).getBaseValue() : 0) * 5));
		if (entity instanceof LivingEntity _livingEntity3 && _livingEntity3.getAttributes().hasAttribute(Attributes.FOLLOW_RANGE))
			_livingEntity3.getAttribute(Attributes.FOLLOW_RANGE)
					.setBaseValue(Math.max(entity instanceof LivingEntity _livingEntity2 && _livingEntity2.getAttributes().hasAttribute(Attributes.FOLLOW_RANGE) ? _livingEntity2.getAttribute(Attributes.FOLLOW_RANGE).getBaseValue() : 0, 48));
		if (entity instanceof LivingEntity _livingEntity5 && _livingEntity5.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED))
			_livingEntity5.getAttribute(Attributes.MOVEMENT_SPEED)
					.setBaseValue(((entity instanceof LivingEntity _livingEntity4 && _livingEntity4.getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED) ? _livingEntity4.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue() : 0) * 1.5));
		entity.setCustomName(Component.literal((entity.getDisplayName().getString() + "" + Component.translatable("entity.goety_unique.raid_captain_title").getString())));
		if (ModList.get().isLoaded("goetyawaken")) {
			if (entity instanceof Pillager || entity instanceof Vindicator) {
				{
					Entity _ent = entity;
					if (!_ent.level().isClientSide() && _ent.getServer() != null) {
						_ent.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, _ent.position(), _ent.getRotationVector(), _ent.level() instanceof ServerLevel ? (ServerLevel) _ent.level() : null, 4,
								_ent.getName().getString(), _ent.getDisplayName(), _ent.level().getServer(), _ent), "data modify entity @s ArmorEnhancement set value true");
					}
				}
			} else {
				if (entity instanceof LivingEntity _livingEntity13 && _livingEntity13.getAttributes().hasAttribute(Attributes.ARMOR))
					_livingEntity13.getAttribute(Attributes.ARMOR).setBaseValue(15);
				if (entity instanceof LivingEntity _livingEntity14 && _livingEntity14.getAttributes().hasAttribute(Attributes.ARMOR_TOUGHNESS))
					_livingEntity14.getAttribute(Attributes.ARMOR_TOUGHNESS).setBaseValue(4);
			}
			if ((ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString()).equals("goety:conquillager")) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack = new ItemStack(ForgeRegistries.ITEMS.getValue(ResourceLocation.parse("goetyawaken:harp_crossbow"))).copy();
					_setstack.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
			}
			if (entity instanceof Pillager) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack = new ItemStack(ForgeRegistries.ITEMS.getValue(ResourceLocation.parse("goetyawaken:the_slicer"))).copy();
					_setstack.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
			}
			if (entity instanceof Vindicator) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack = new ItemStack(ForgeRegistries.ITEMS.getValue(ResourceLocation.parse("goetyawaken:double_axe"))).copy();
					_setstack.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
			}
		} else {
			if (entity instanceof Vindicator) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack = new ItemStack(GoetyUniqueModItems.WHIRLWIND_AXE.get()).copy();
					_setstack.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
			}
			if (entity instanceof LivingEntity _livingEntity26 && _livingEntity26.getAttributes().hasAttribute(Attributes.ARMOR))
				_livingEntity26.getAttribute(Attributes.ARMOR).setBaseValue(15);
			if (entity instanceof LivingEntity _livingEntity27 && _livingEntity27.getAttributes().hasAttribute(Attributes.ARMOR_TOUGHNESS))
				_livingEntity27.getAttribute(Attributes.ARMOR_TOUGHNESS).setBaseValue(4);
		}
		if (ModList.get().isLoaded("irons_spellbooks")) {
			if ((ForgeRegistries.ENTITY_TYPES.getKey(entity.getType()).toString()).equals("goety:inquillager")) {
				if (entity instanceof LivingEntity _entity) {
					ItemStack _setstack = new ItemStack(ForgeRegistries.ITEMS.getValue(ResourceLocation.parse("irons_spellbooks:magehunter"))).copy();
					_setstack.setCount(1);
					_entity.setItemInHand(InteractionHand.MAIN_HAND, _setstack);
					if (_entity instanceof Player _player)
						_player.getInventory().setChanged();
				}
			}
		}
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(ResourceLocation.parse("forge:tools/weapons")))) {
			(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(Enchantments.SHARPNESS, Mth.nextInt(RandomSource.create(), 1, 5));
		}
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(ResourceLocation.parse("forge:tools/crossbows")))) {
			(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(Enchantments.QUICK_CHARGE, Mth.nextInt(RandomSource.create(), 1, 5));
			(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(Enchantments.PIERCING, Mth.nextInt(RandomSource.create(), 1, 4));
		}
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).is(ItemTags.create(ResourceLocation.parse("forge:tools/bows")))) {
			(entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(Enchantments.POWER_ARROWS, Mth.nextInt(RandomSource.create(), 1, 5));
		}
		{
			Entity _entity = entity;
			if (_entity instanceof Player _player) {
				_player.getInventory().armor.set(3, new ItemStack(GoetyUniqueModItems.MYSTERY_BANNER.get()));
				_player.getInventory().setChanged();
			} else if (_entity instanceof LivingEntity _living) {
				_living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(GoetyUniqueModItems.MYSTERY_BANNER.get()));
			}
		}
		{
			if (entity instanceof net.minecraft.world.entity.Mob _mob) {
				_mob.setGuaranteedDrop(net.minecraft.world.entity.EquipmentSlot.HEAD);
			}
		}
		for (int index0 = 0; index0 < Mth.nextInt(RandomSource.create(), (int) Math.min(GUConfig.raidCaptainServantLowerLimit, GUConfig.raidCaptainServantCap),
				(int) Math.max(GUConfig.raidCaptainServantLowerLimit, GUConfig.raidCaptainServantCap)); index0++) {
			{
				if (!world.isClientSide() && world instanceof ServerLevel _level) {
					TagKey<EntityType<?>> _tag = TagKey.create(Registries.ENTITY_TYPE, new ResourceLocation("goety_unique", "raid_captain_capable_servants"));
					net.minecraftforge.registries.tags.ITag<EntityType<?>> _forgeTag = net.minecraftforge.registries.ForgeRegistries.ENTITY_TYPES.tags().getTag(_tag);
					if (_forgeTag.isBound() && !_forgeTag.isEmpty()) {
						EntityType<?> _type = _forgeTag.getRandomElement(_level.random).orElse(null);
						if (_type != null) {
							Entity _summoned = _type.create(_level);
							if (_summoned instanceof net.minecraft.world.entity.Mob _mob) {
								_mob.finalizeSpawn(_level, _level.getCurrentDifficultyAt(entity.blockPosition()), net.minecraft.world.entity.MobSpawnType.MOB_SUMMONED, null, null);
								CompoundTag _nbt = new CompoundTag();
								_summoned.save(_nbt);
								_nbt.putUUID("Owner", entity.getUUID());
								_nbt.putBoolean("Tamed", true);
								_nbt.putBoolean("Tame", true);
								_summoned.load(_nbt);
								if (_summoned instanceof com.Polarice3.Goety.api.entities.IOwned _owned && entity instanceof LivingEntity _owner) {
									_owned.setTrueOwner(_owner);
								}
								_summoned.moveTo(entity.getX() + _level.random.nextInt(3) - 1, entity.getY(), entity.getZ() + _level.random.nextInt(3) - 1, entity.getYRot(), entity.getXRot());
								_level.addFreshEntity(_summoned);
							}
						}
					}
				}
			}
		}
		if (entity instanceof LivingEntity _entity)
			_entity.setHealth((float) (entity instanceof LivingEntity _livingEntity52 && _livingEntity52.getAttributes().hasAttribute(Attributes.MAX_HEALTH) ? _livingEntity52.getAttribute(Attributes.MAX_HEALTH).getValue() : 0));
	}
}