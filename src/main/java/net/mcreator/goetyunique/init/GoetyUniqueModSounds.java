/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.goetyunique.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.goetyunique.GoetyUniqueMod;

public class GoetyUniqueModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, GoetyUniqueMod.MODID);
	public static final RegistryObject<SoundEvent> ENTITY_SOULBOLT_SHOOT = REGISTRY.register("entity.soulbolt.shoot", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "entity.soulbolt.shoot")));
	public static final RegistryObject<SoundEvent> ENTITY_SOULBOLT_HIT = REGISTRY.register("entity.soulbolt.hit", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "entity.soulbolt.hit")));
	public static final RegistryObject<SoundEvent> ENTITY_THUNDER_ARROW_SHOOT = REGISTRY.register("entity.thunder_arrow.shoot",
			() -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "entity.thunder_arrow.shoot")));
	public static final RegistryObject<SoundEvent> ENTITY_VOID_ARROW_SHOOT = REGISTRY.register("entity.void_arrow.shoot", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "entity.void_arrow.shoot")));
	public static final RegistryObject<SoundEvent> ENTITY_MINICORRUPTIONBEAM_SHOOT = REGISTRY.register("entity.minicorruptionbeam.shoot",
			() -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "entity.minicorruptionbeam.shoot")));
	public static final RegistryObject<SoundEvent> BLOCK_BEACON_OPEN = REGISTRY.register("block.beacon.open", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "block.beacon.open")));
	public static final RegistryObject<SoundEvent> BLOCK_DARK_ALTAR_PICK_POWER_BOW = REGISTRY.register("block.dark_altar.pick.power_bow",
			() -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "block.dark_altar.pick.power_bow")));
	public static final RegistryObject<SoundEvent> BLOCK_DARK_ALTAR_PICK_ELITE_POWER_BOW = REGISTRY.register("block.dark_altar.pick.elite_power_bow",
			() -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "block.dark_altar.pick.elite_power_bow")));
	public static final RegistryObject<SoundEvent> BLOCK_DARK_ALTAR_PICK_SOUL_CROSSBOW = REGISTRY.register("block.dark_altar.pick.soul_crossbow",
			() -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "block.dark_altar.pick.soul_crossbow")));
	public static final RegistryObject<SoundEvent> BLOCK_DARK_ALTAR_PICK_CORRUPTED_CROSSBOW = REGISTRY.register("block.dark_altar.pick.corrupted_crossbow",
			() -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "block.dark_altar.pick.corrupted_crossbow")));
	public static final RegistryObject<SoundEvent> BLOCK_DARK_ALTAR_PICK_CLAYMORE = REGISTRY.register("block.dark_altar.pick.claymore",
			() -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "block.dark_altar.pick.claymore")));
	public static final RegistryObject<SoundEvent> BLOCK_DARK_ALTAR_PICK_SOUL_HEAL = REGISTRY.register("block.dark_altar.pick.soul_heal",
			() -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "block.dark_altar.pick.soul_heal")));
	public static final RegistryObject<SoundEvent> BLOCK_DARK_ALTAR_PICK_LIGHTNING_QUIVER = REGISTRY.register("block.dark_altar.pick.lightning_quiver",
			() -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "block.dark_altar.pick.lightning_quiver")));
	public static final RegistryObject<SoundEvent> BLOCK_DARK_ALTAR_PICK_VOID_QUIVER = REGISTRY.register("block.dark_altar.pick.void_quiver",
			() -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "block.dark_altar.pick.void_quiver")));
	public static final RegistryObject<SoundEvent> ITEM_POWERBOW_SHOOT = REGISTRY.register("item.powerbow.shoot", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "item.powerbow.shoot")));
	public static final RegistryObject<SoundEvent> ITEM_EILTEPOWERBOW_SHOOT = REGISTRY.register("item.eiltepowerbow.shoot", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "item.eiltepowerbow.shoot")));
	public static final RegistryObject<SoundEvent> ITEM_CALL_OF_THE_VOID_FUSE_SHOT = REGISTRY.register("item.call_of_the_void.fuse_shot",
			() -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "item.call_of_the_void.fuse_shot")));
	public static final RegistryObject<SoundEvent> BLOCK_DARK_ALTAR_PICK_CALL_OF_THE_VOID = REGISTRY.register("block.dark_altar.pick.call_of_the_void",
			() -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "block.dark_altar.pick.call_of_the_void")));
	public static final RegistryObject<SoundEvent> RAID_CAPTAIN_MUSIC = REGISTRY.register("raid_captain_music", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("goety_unique", "raid_captain_music")));
}