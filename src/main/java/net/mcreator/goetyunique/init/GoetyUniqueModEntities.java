/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.goetyunique.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;

import net.mcreator.goetyunique.entity.VoidGolemEntity;
import net.mcreator.goetyunique.entity.VoidArrowEntity;
import net.mcreator.goetyunique.entity.ThunderArrowEntity;
import net.mcreator.goetyunique.entity.SoulProjectileEntity;
import net.mcreator.goetyunique.entity.SoulBoltEntity;
import net.mcreator.goetyunique.entity.MiniCorruptionBeamEntity;
import net.mcreator.goetyunique.entity.HauntedHorseArmorEntity;
import net.mcreator.goetyunique.entity.GiantFireworkEntity;
import net.mcreator.goetyunique.entity.DeathArrowEntity;
import net.mcreator.goetyunique.GoetyUniqueMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class GoetyUniqueModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, GoetyUniqueMod.MODID);
	public static final RegistryObject<EntityType<SoulBoltEntity>> SOUL_BOLT = register("soul_bolt",
			EntityType.Builder.<SoulBoltEntity>of(SoulBoltEntity::new, MobCategory.MISC).setCustomClientFactory(SoulBoltEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<GiantFireworkEntity>> GIANT_FIREWORK = register("giant_firework",
			EntityType.Builder.<GiantFireworkEntity>of(GiantFireworkEntity::new, MobCategory.MISC).setCustomClientFactory(GiantFireworkEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<ThunderArrowEntity>> THUNDER_ARROW = register("thunder_arrow",
			EntityType.Builder.<ThunderArrowEntity>of(ThunderArrowEntity::new, MobCategory.MISC).setCustomClientFactory(ThunderArrowEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<VoidArrowEntity>> VOID_ARROW = register("void_arrow",
			EntityType.Builder.<VoidArrowEntity>of(VoidArrowEntity::new, MobCategory.MISC).setCustomClientFactory(VoidArrowEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<MiniCorruptionBeamEntity>> MINI_CORRUPTION_BEAM = register("mini_corruption_beam", EntityType.Builder.<MiniCorruptionBeamEntity>of(MiniCorruptionBeamEntity::new, MobCategory.MISC)
			.setCustomClientFactory(MiniCorruptionBeamEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<DeathArrowEntity>> DEATH_ARROW = register("death_arrow",
			EntityType.Builder.<DeathArrowEntity>of(DeathArrowEntity::new, MobCategory.MISC).setCustomClientFactory(DeathArrowEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<SoulProjectileEntity>> SOUL_PROJECTILE = register("soul_projectile",
			EntityType.Builder.<SoulProjectileEntity>of(SoulProjectileEntity::new, MobCategory.MISC).setCustomClientFactory(SoulProjectileEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));
	public static final RegistryObject<EntityType<HauntedHorseArmorEntity>> HAUNTED_HORSE_ARMOR = register("haunted_horse_armor",
			EntityType.Builder.<HauntedHorseArmorEntity>of(HauntedHorseArmorEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(HauntedHorseArmorEntity::new)

					.sized(1.3964844f, 1.6f));
	public static final RegistryObject<EntityType<VoidGolemEntity>> VOID_GOLEM = register("void_golem",
			EntityType.Builder.<VoidGolemEntity>of(VoidGolemEntity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(VoidGolemEntity::new)

					.sized(2.7f, 3.9f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			HauntedHorseArmorEntity.init();
			VoidGolemEntity.init();
		});
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(HAUNTED_HORSE_ARMOR.get(), HauntedHorseArmorEntity.createAttributes().build());
		event.put(VOID_GOLEM.get(), VoidGolemEntity.createAttributes().build());
	}
}