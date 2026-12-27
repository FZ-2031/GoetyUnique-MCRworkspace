package net.mcreator.goetyunique;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;
import net.mcreator.goetyunique.init.GoetyUniqueModItems;

/**
 * 神秘旗帜（MysteryBanner）头槽装备处理器。
 * ①装备更换 → refresh 实体尺寸 + 登记/撤销首领特性（小 boss 条 + 战斗音乐）
 * ②尺寸事件 → 碰撞箱与实体尺寸实时放大 1.5 × (1 + 强化附魔等级)
 * ③加入世界 → NBT 读入装备不算"变化"，补刀 refresh；顺带补登记首领特性
 */
@Mod.EventBusSubscriber(modid = "goety_unique")
public class MysteryBannerHandler {

	private static final TagKey<EntityType<?>> CAPTAIN_TAG = TagKey.create(Registries.ENTITY_TYPE,
			new ResourceLocation("goety_unique", "raid_captain_capable_illagers"));
	private static final String MUSIC_THEME = "goety_unique:raid_captain_music";

	private static boolean isMysteryBanner(ItemStack stack) {
		return stack.getItem() == GoetyUniqueModItems.MYSTERY_BANNER.get();
	}

	/** 头槽物品对应的实时缩放倍率（无状态，Size 事件两端都调它） */
	private static float bannerScale(ItemStack head) {
		int lvl = head.getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get());
		return 1.5F * (1 + lvl);
	}

	// ① 装备更换（Forge 文档注明：本事件仅服务端触发）
	@SubscribeEvent
	public static void onEquip(LivingEquipmentChangeEvent event) {
		if (event.getSlot() != EquipmentSlot.HEAD)
			return;
		boolean was = isMysteryBanner(event.getFrom());
		boolean now = isMysteryBanner(event.getTo());
		if (was == now)
			return;
		event.getEntity().refreshDimensions();
		if (now)
			applyCaptainFeatures(event.getEntity());
		else
			removeCaptainFeatures(event.getEntity());
	}

	// ② 尺寸事件：只读头槽物品，实时放大（scale 保留原形状与视线高度）
	// 警告：本事件在 Entity 构造函数内部也会触发一次，此时 Player 的 inventory、
	// Mob 的 handItems/armorItems 尚未初始化，读装备会 NPE（曾导致玩家被踢、
	// 所有生物无法生成）。用 try/catch 跳过构造期求值——那时装备必为空，跳过永远正确。
	@SubscribeEvent
	public static void onSize(EntityEvent.Size event) {
		if (!(event.getEntity() instanceof LivingEntity living))
			return;
		ItemStack head;
		try {
			head = living.getItemBySlot(EquipmentSlot.HEAD);
		} catch (NullPointerException constructionNotDone) {
			return; // 构造函数触发的求值，装备字段还没就绪
		}
		if (isMysteryBanner(head))
			event.setNewSize(event.getNewSize().scale(bannerScale(head)), true);
	}

	// ③ 重载补刀：装备从 NBT 读入不算"变化"，不会触发①
	@SubscribeEvent
	public static void onJoin(EntityJoinLevelEvent event) {
		if (event.getEntity() instanceof LivingEntity living) {
			ItemStack head = living.getItemBySlot(EquipmentSlot.HEAD);
			if (isMysteryBanner(head)) {
				living.refreshDimensions();
				applyCaptainFeatures(living);
			}
		}
	}

	// ===== 首领特性：小 boss 条 + 战斗音乐 =====

	private static void applyCaptainFeatures(LivingEntity entity) {
		if (entity.level().isClientSide() || !(entity instanceof Mob mob))
			return;
		if (!mob.getType().is(CAPTAIN_TAG))
			return;
		MinibossBarHandler.register(mob);
		// BossMusicHandler 的 NBT 用法：主题写入 ForgeData，它锁定玩家目标时才开曲。
		// register/写入均幂等：存档重载、/summon 直接带 NBT 装备都能被 ③ 兜底补登记。
		mob.getPersistentData().putString("GUBossMusicTheme", MUSIC_THEME);
	}

	private static void removeCaptainFeatures(LivingEntity entity) {
		if (entity.level().isClientSide() || !(entity instanceof Mob mob))
			return;
		if (!mob.getType().is(CAPTAIN_TAG))
			return;
		MinibossBarHandler.unregister(mob);
		mob.getPersistentData().remove("GUBossMusicTheme");
		BossMusicHandler.stop(mob); // 正在播则掐曲并放尾声；没在播则无事发生
	}
}
