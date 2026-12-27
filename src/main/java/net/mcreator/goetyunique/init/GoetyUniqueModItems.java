/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.goetyunique.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.item.ItemProperties;

import net.mcreator.goetyunique.procedures.OverchargedLevelsProcedure;
import net.mcreator.goetyunique.procedures.NoArrowsProcedure;
import net.mcreator.goetyunique.procedures.ItemsActivatedProcedure;
import net.mcreator.goetyunique.procedures.IsHelmetSlotItemProcedure;
import net.mcreator.goetyunique.procedures.CrossbowChargedProcedure;
import net.mcreator.goetyunique.procedures.CorruptedCrossbowBeamsProcedure;
import net.mcreator.goetyunique.procedures.CallOfTheVoidChargesProcedure;
import net.mcreator.goetyunique.procedures.BowTicksProcedure;
import net.mcreator.goetyunique.item.WhirlwindAxeItem;
import net.mcreator.goetyunique.item.VoidedArrowItem;
import net.mcreator.goetyunique.item.VoidQuiverItem;
import net.mcreator.goetyunique.item.ThunderingArrowItem;
import net.mcreator.goetyunique.item.SoulProjectileIconItem;
import net.mcreator.goetyunique.item.SoulCrossbowItem;
import net.mcreator.goetyunique.item.SinisterSwordItem;
import net.mcreator.goetyunique.item.PowerBowItem;
import net.mcreator.goetyunique.item.MysteryBannerItem;
import net.mcreator.goetyunique.item.LullabyBladeItem;
import net.mcreator.goetyunique.item.LightningQuiverItem;
import net.mcreator.goetyunique.item.GoetyUniqueIconItem;
import net.mcreator.goetyunique.item.GiantFireworkRocketItem;
import net.mcreator.goetyunique.item.ForgingCoreItem;
import net.mcreator.goetyunique.item.ElitePowerBowItem;
import net.mcreator.goetyunique.item.DuplicationCoreItem;
import net.mcreator.goetyunique.item.DarkshardItem;
import net.mcreator.goetyunique.item.CursedRangerItem;
import net.mcreator.goetyunique.item.CursedHorseArmorItem;
import net.mcreator.goetyunique.item.CorruptedCrossbowItem;
import net.mcreator.goetyunique.item.CloseRangerItem;
import net.mcreator.goetyunique.item.CaptainSpawnerItem;
import net.mcreator.goetyunique.item.CallOfTheVoidItem;
import net.mcreator.goetyunique.item.CacaphonousCleaverItem;
import net.mcreator.goetyunique.item.BroadswordItem;
import net.mcreator.goetyunique.item.AmethystAlloyIngotItem;
import net.mcreator.goetyunique.GoetyUniqueMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class GoetyUniqueModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, GoetyUniqueMod.MODID);
	public static final RegistryObject<Item> POWER_BOW = REGISTRY.register("power_bow", PowerBowItem::new);
	public static final RegistryObject<Item> ELITE_POWER_BOW = REGISTRY.register("elite_power_bow", ElitePowerBowItem::new);
	public static final RegistryObject<Item> SOUL_CROSSBOW = REGISTRY.register("soul_crossbow", SoulCrossbowItem::new);
	public static final RegistryObject<Item> FORGING_CORE = REGISTRY.register("forging_core", ForgingCoreItem::new);
	public static final RegistryObject<Item> DUPLICATION_CORE = REGISTRY.register("duplication_core", DuplicationCoreItem::new);
	public static final RegistryObject<Item> LIGHTNING_QUIVER = REGISTRY.register("lightning_quiver", LightningQuiverItem::new);
	public static final RegistryObject<Item> GIANT_FIREWORK_ROCKET = REGISTRY.register("giant_firework_rocket", GiantFireworkRocketItem::new);
	public static final RegistryObject<Item> THUNDERING_ARROW = REGISTRY.register("thundering_arrow", ThunderingArrowItem::new);
	public static final RegistryObject<Item> VOIDED_ARROW = REGISTRY.register("voided_arrow", VoidedArrowItem::new);
	public static final RegistryObject<Item> VOID_QUIVER = REGISTRY.register("void_quiver", VoidQuiverItem::new);
	public static final RegistryObject<Item> CORRUPTED_CROSSBOW = REGISTRY.register("corrupted_crossbow", CorruptedCrossbowItem::new);
	public static final RegistryObject<Item> GOETY_UNIQUE_ICON = REGISTRY.register("goety_unique_icon", GoetyUniqueIconItem::new);
	public static final RegistryObject<Item> CACAPHONOUS_CLEAVER = REGISTRY.register("cacaphonous_cleaver", CacaphonousCleaverItem::new);
	public static final RegistryObject<Item> SOUL_PROJECTILE_ICON = REGISTRY.register("soul_projectile_icon", SoulProjectileIconItem::new);
	public static final RegistryObject<Item> AMETHYST_ALLOY_INGOT = REGISTRY.register("amethyst_alloy_ingot", AmethystAlloyIngotItem::new);
	public static final RegistryObject<Item> DARKSHARD = REGISTRY.register("darkshard", DarkshardItem::new);
	public static final RegistryObject<Item> POLISHED_OBSIDIAN = block(GoetyUniqueModBlocks.POLISHED_OBSIDIAN);
	public static final RegistryObject<Item> POLISHED_OBSIDIAN_STAIRS = block(GoetyUniqueModBlocks.POLISHED_OBSIDIAN_STAIRS);
	public static final RegistryObject<Item> POLISHED_OBSIDIAN_SLAB = block(GoetyUniqueModBlocks.POLISHED_OBSIDIAN_SLAB);
	public static final RegistryObject<Item> POLISHED_OBSIDIAN_WALL = block(GoetyUniqueModBlocks.POLISHED_OBSIDIAN_WALL);
	public static final RegistryObject<Item> CHISELED_POLISHED_OBSIDIAN = block(GoetyUniqueModBlocks.CHISELED_POLISHED_OBSIDIAN);
	public static final RegistryObject<Item> OBSIDIAN_LIGHT = block(GoetyUniqueModBlocks.OBSIDIAN_LIGHT);
	public static final RegistryObject<Item> SNOUT_PATTERN_OBSIDIAN_LIGHT = block(GoetyUniqueModBlocks.SNOUT_PATTERN_OBSIDIAN_LIGHT);
	public static final RegistryObject<Item> HUNGER_PATTERN_OBSIDIAN_LIGHT = block(GoetyUniqueModBlocks.HUNGER_PATTERN_OBSIDIAN_LIGHT);
	public static final RegistryObject<Item> SPIKE_PATTERN_OBSIDIAN_LIGHT = block(GoetyUniqueModBlocks.SPIKE_PATTERN_OBSIDIAN_LIGHT);
	public static final RegistryObject<Item> MONSTROSITY_PATTERN_OBSIDIAN_LIGHT = block(GoetyUniqueModBlocks.MONSTROSITY_PATTERN_OBSIDIAN_LIGHT);
	public static final RegistryObject<Item> HALO_PATTERN_OBSIDIAN_LIGHT = block(GoetyUniqueModBlocks.HALO_PATTERN_OBSIDIAN_LIGHT);
	public static final RegistryObject<Item> OBSIDIAN_BEACON = block(GoetyUniqueModBlocks.OBSIDIAN_BEACON, new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).fireResistant());
	public static final RegistryObject<Item> CURSED_RANGER_CHESTPLATE = REGISTRY.register("cursed_ranger_chestplate", CursedRangerItem.Chestplate::new);
	public static final RegistryObject<Item> HAUNTED_HORSE_ARMOR_SPAWN_EGG = REGISTRY.register("haunted_horse_armor_spawn_egg", () -> new ForgeSpawnEggItem(GoetyUniqueModEntities.HAUNTED_HORSE_ARMOR, -14403518, -14732739, new Item.Properties()));
	public static final RegistryObject<Item> CURSED_HORSE_ARMOR = REGISTRY.register("cursed_horse_armor", CursedHorseArmorItem::new);
	public static final RegistryObject<Item> CLOSE_RANGER = REGISTRY.register("close_ranger", CloseRangerItem::new);
	public static final RegistryObject<Item> VOID_GOLEM_SPAWN_EGG = REGISTRY.register("void_golem_spawn_egg", () -> new ForgeSpawnEggItem(GoetyUniqueModEntities.VOID_GOLEM, -16777216, -13434778, new Item.Properties()));
	public static final RegistryObject<Item> CALL_OF_THE_VOID = REGISTRY.register("call_of_the_void", CallOfTheVoidItem::new);
	public static final RegistryObject<Item> BROADSWORD = REGISTRY.register("broadsword", BroadswordItem::new);
	public static final RegistryObject<Item> SINISTER_SWORD = REGISTRY.register("sinister_sword", SinisterSwordItem::new);
	public static final RegistryObject<Item> LULLABY_BLADE = REGISTRY.register("lullaby_blade", LullabyBladeItem::new);
	public static final RegistryObject<Item> WHIRLWIND_AXE = REGISTRY.register("whirlwind_axe", WhirlwindAxeItem::new);
	public static final RegistryObject<Item> MYSTERY_BANNER = REGISTRY.register("mystery_banner", MysteryBannerItem::new);
	public static final RegistryObject<Item> CAPTAIN_SPAWNER = REGISTRY.register("captain_spawner", CaptainSpawnerItem::new);

	// Start of user code block custom items
	// End of user code block custom items
	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return block(block, new Item.Properties());
	}

	private static RegistryObject<Item> block(RegistryObject<Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}

	@SubscribeEvent
	@OnlyIn(Dist.CLIENT)
	public static void clientLoad(FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			ItemProperties.register(POWER_BOW.get(), ResourceLocation.parse("goety_unique:power_bow_ticks"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float) BowTicksProcedure.execute(entity, itemStackToRender));
			ItemProperties.register(ELITE_POWER_BOW.get(), ResourceLocation.parse("goety_unique:elite_power_bow_ticks"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float) BowTicksProcedure.execute(entity, itemStackToRender));
			ItemProperties.register(ELITE_POWER_BOW.get(), ResourceLocation.parse("goety_unique:elite_power_bow_levels"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float) OverchargedLevelsProcedure.execute(entity));
			ItemProperties.register(SOUL_CROSSBOW.get(), ResourceLocation.parse("goety_unique:soul_crossbow_ticks"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float) BowTicksProcedure.execute(entity, itemStackToRender));
			ItemProperties.register(SOUL_CROSSBOW.get(), ResourceLocation.parse("goety_unique:soul_crossbow_charged"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float) CrossbowChargedProcedure.execute(itemStackToRender));
			ItemProperties.register(LIGHTNING_QUIVER.get(), ResourceLocation.parse("goety_unique:lightning_quiver_activated"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float) ItemsActivatedProcedure.execute(itemStackToRender));
			ItemProperties.register(LIGHTNING_QUIVER.get(), ResourceLocation.parse("goety_unique:lightning_quiver_ranout"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float) NoArrowsProcedure.execute(itemStackToRender));
			ItemProperties.register(VOID_QUIVER.get(), ResourceLocation.parse("goety_unique:void_quiver_activated"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float) ItemsActivatedProcedure.execute(itemStackToRender));
			ItemProperties.register(VOID_QUIVER.get(), ResourceLocation.parse("goety_unique:void_quiver_runout"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float) NoArrowsProcedure.execute(itemStackToRender));
			ItemProperties.register(CORRUPTED_CROSSBOW.get(), ResourceLocation.parse("goety_unique:corrupted_crossbow_ticks"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float) BowTicksProcedure.execute(entity, itemStackToRender));
			ItemProperties.register(CORRUPTED_CROSSBOW.get(), ResourceLocation.parse("goety_unique:corrupted_crossbow_charged"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float) CrossbowChargedProcedure.execute(itemStackToRender));
			ItemProperties.register(CORRUPTED_CROSSBOW.get(), ResourceLocation.parse("goety_unique:corrupted_crossbow_beams"),
					(itemStackToRender, clientWorld, entity, itemEntityId) -> (float) CorruptedCrossbowBeamsProcedure.execute(itemStackToRender));
			ItemProperties.register(CLOSE_RANGER.get(), ResourceLocation.parse("goety_unique:close_ranger_ticks"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float) BowTicksProcedure.execute(entity, itemStackToRender));
			ItemProperties.register(CLOSE_RANGER.get(), ResourceLocation.parse("goety_unique:close_ranger_charged"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float) CrossbowChargedProcedure.execute(itemStackToRender));
			ItemProperties.register(CALL_OF_THE_VOID.get(), ResourceLocation.parse("goety_unique:call_of_the_void_ticks"), (itemStackToRender, clientWorld, entity, itemEntityId) -> (float) BowTicksProcedure.execute(entity, itemStackToRender));
			ItemProperties.register(CALL_OF_THE_VOID.get(), ResourceLocation.parse("goety_unique:call_of_the_void_charges"),
					(itemStackToRender, clientWorld, entity, itemEntityId) -> (float) CallOfTheVoidChargesProcedure.execute(entity != null ? entity.level() : clientWorld, itemStackToRender));
			ItemProperties.register(MYSTERY_BANNER.get(), ResourceLocation.parse("goety_unique:mystery_banner_wore_on_head"),
					(itemStackToRender, clientWorld, entity, itemEntityId) -> (float) IsHelmetSlotItemProcedure.execute(entity, itemStackToRender));
		});
	}
}