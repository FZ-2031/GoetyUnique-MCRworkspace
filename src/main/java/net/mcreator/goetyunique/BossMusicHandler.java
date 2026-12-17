package net.mcreator.goetyunique;

import net.minecraft.network.protocol.game.ClientboundStopSoundPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/**
 * 通用 boss 战斗音乐管理器（事件驱动精简版，与 MCreator 全局触发器
 * "Entity sets its attack target" 同一底层事件 LivingSetAttackTargetEvent）。
 * 生命周期：生物带 ForgeData.BossMusicTheme 标签 → 锁定玩家目标时开曲（即时）
 *           → 目标清空（脱战）静默掐断 → 死亡/移除掐断并播 "<主题>_post" 尾声
 *           （缺失回落 boss_post_second）。
 * 用法：
 *   NBT：/summon <bossID> ~ ~ ~ {ForgeData:{BossMusicTheme:"goety:ender_keeper_theme"}}
 *   代码：BossMusicHandler.start(mob, "goety:apostle_theme");  // 无视门控立即播
 *         BossMusicHandler.stop(mob);                          // 手动掐+尾声
 */
@Mod.EventBusSubscriber(modid = "goety_unique")
public class BossMusicHandler {

	private static final org.apache.logging.log4j.Logger LOGGER =
			org.apache.logging.log4j.LogManager.getLogger("BossMusicHandler");

	private static class Session {
		final Mob boss;
		final ResourceLocation theme;
		final ResourceLocation post;
		final float volume;
		final float postPitch;

		Session(Mob boss, ResourceLocation theme, ResourceLocation post, float volume, float postPitch) {
			this.boss = boss; this.theme = theme; this.post = post;
			this.volume = volume; this.postPitch = postPitch;
		}
	}

	private static final Map<UUID, Session> SESSIONS = new HashMap<>();

	// ===== 触发器：实体设定攻击目标 =====
	@SubscribeEvent
	public static void onSetAttackTarget(LivingChangeTargetEvent event) {
		if (event.getEntity().level().isClientSide() || !(event.getEntity() instanceof Mob mob)) return;
		LivingEntity target = event.getNewTarget();

		if (target instanceof ServerPlayer) {
			// 锁定玩家 → 开曲（已在播则跳过，防 AI 反复 setTarget 重播）
			if (SESSIONS.containsKey(mob.getUUID())) return;
			String themeId = mob.getPersistentData().getString("GUBossMusicTheme");
			if (themeId.isEmpty()) return;
			float volume = mob.getPersistentData().getFloat("GUBossMusicVolume");
			LOGGER.info("aggro hit: {} target={}", mob.getType(), target.getName().getString());
			playTheme(mob, themeId, volume > 0 ? volume : 4.0F);
		} else if (target == null) {
			// 目标清空（脱战）→ 静默掐断，不放尾声
			Session s = SESSIONS.remove(mob.getUUID());
			if (s != null) sendStopPacket((ServerLevel) mob.level(), s);
		}
		// 目标是其他生物：什么都不做（音乐继续，除非清空目标或死亡）
	}

	// ===== 每刻看门狗：死亡/移除收尾（掐曲 + 尾声）=====
	@SubscribeEvent
	public static void onLevelTick(TickEvent.LevelTickEvent event) {
		if (event.phase != TickEvent.Phase.END || event.level.isClientSide() || SESSIONS.isEmpty()) return;
		Iterator<Session> sit = SESSIONS.values().iterator();
		while (sit.hasNext()) {
			Session s = sit.next();
			if (s.boss.level() != event.level) continue;
			if (!s.boss.isAlive() || s.boss.isRemoved()) {
				sit.remove();
				sendStopPacket((ServerLevel) event.level, s);
				playPost((ServerLevel) event.level, s, s.boss.blockPosition());
			}
		}
	}

	// ===== 手动入口 =====
	public static void start(Mob boss, String themeId) {
		playTheme(boss, themeId, 4.0F);
	}

	public static void start(Mob boss, String themeId, float volume) {
		playTheme(boss, themeId, volume);
	}

	/** 手动掐断并播放尾声。 */
	public static void stop(Mob boss) {
		Session s = SESSIONS.remove(boss.getUUID());
		if (s != null && boss.level() instanceof ServerLevel level) {
			sendStopPacket(level, s);
			playPost(level, s, boss.blockPosition());
		}
	}

	// ===== 内部 =====
	private static void playTheme(Mob boss, String themeId, float volume) {
		if (boss.level().isClientSide() || !(boss.level() instanceof ServerLevel level)) return;
		ResourceLocation theme = ResourceLocation.tryParse(themeId);
		SoundEvent sound = theme == null ? null : ForgeRegistries.SOUND_EVENTS.getValue(theme);
		if (sound == null) {
			LOGGER.info("theme not found: {}", themeId);
			return;
		}
		Session old = SESSIONS.remove(boss.getUUID());
		if (old != null) sendStopPacket(level, old);
		level.playSound(null, boss.blockPosition(), sound, SoundSource.RECORDS, volume, 1.0F);

		ResourceLocation post = ResourceLocation.tryParse(
				theme.getNamespace() + ":" + theme.getPath() + "_post");
		if (ForgeRegistries.SOUND_EVENTS.getValue(post) == null) {
			post = ResourceLocation.tryParse("goety:boss_post_second");   // 回落共用尾声
		}
		SESSIONS.put(boss.getUUID(), new Session(boss, theme, post, volume, 0.825F));
	}

	private static void sendStopPacket(ServerLevel level, Session s) {
		ClientboundStopSoundPacket packet = new ClientboundStopSoundPacket(s.theme, SoundSource.RECORDS);
		for (ServerPlayer player : level.players()) {
			player.connection.send(packet);
		}
	}

	private static void playPost(ServerLevel level, Session s, net.minecraft.core.BlockPos pos) {
		SoundEvent post = s.post == null ? null : ForgeRegistries.SOUND_EVENTS.getValue(s.post);
		if (post != null) {
			level.playSound(null, pos, post, SoundSource.RECORDS, s.volume, s.postPitch);
		}
	}
}
