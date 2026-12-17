package net.mcreator.goetyunique;

@net.minecraftforge.fml.common.Mod.EventBusSubscriber(modid = "goety_unique")
public class MinibossBarHandler {

	private static final java.util.Map<java.util.UUID, net.minecraft.server.level.ServerBossEvent> BARS = new java.util.HashMap<>();
	private static final java.util.Map<java.util.UUID, net.minecraft.world.entity.Mob> MOBS = new java.util.HashMap<>();
	private static final String TAG = "GUMinibossBar";
	private static final double TRACK_RANGE_SQR = 64.0D * 64.0D;

	public static void register(net.minecraft.world.entity.Mob mob) {
		if (mob.level().isClientSide() || BARS.containsKey(mob.getUUID()))
			return;
		mob.getPersistentData().putBoolean(TAG, true);
		net.minecraft.server.level.ServerBossEvent bar = new net.minecraft.server.level.ServerBossEvent(
				mob.getDisplayName(), net.minecraft.world.BossEvent.BossBarColor.RED,
				net.minecraft.world.BossEvent.BossBarOverlay.PROGRESS);
		BARS.put(mob.getUUID(), bar);
		MOBS.put(mob.getUUID(), mob);
		goetyCall("addBossBar", bar.getId(), mob);
	}

	@net.minecraftforge.eventbus.api.SubscribeEvent
	public static void onEntityJoin(net.minecraftforge.event.entity.EntityJoinLevelEvent event) {
		if (event.getLevel().isClientSide())
			return;
		if (event.getEntity() instanceof net.minecraft.world.entity.Mob mob
				&& mob.getPersistentData().getBoolean(TAG)) {
			register(mob);
		}
	}

	@net.minecraftforge.eventbus.api.SubscribeEvent
	public static void onLevelTick(net.minecraftforge.event.TickEvent.LevelTickEvent event) {
		if (event.phase != net.minecraftforge.event.TickEvent.Phase.END
				|| event.side != net.minecraftforge.fml.LogicalSide.SERVER
				|| !(event.level instanceof net.minecraft.server.level.ServerLevel level)
				|| BARS.isEmpty())
			return;
		java.util.Iterator<java.util.Map.Entry<java.util.UUID, net.minecraft.server.level.ServerBossEvent>> it =
				BARS.entrySet().iterator();
		while (it.hasNext()) {
			java.util.Map.Entry<java.util.UUID, net.minecraft.server.level.ServerBossEvent> entry = it.next();
			net.minecraft.server.level.ServerBossEvent bar = entry.getValue();
			net.minecraft.world.entity.Mob mob = MOBS.get(entry.getKey());
			// 实体已死亡/已被移除（含 /kill、discard、无死亡动画的移除）→ 摘条并清理两侧表
			if (mob == null || !mob.isAlive() || mob.isRemoved()) {
				bar.removeAllPlayers();
				goetyCall("removeBossBar", bar.getId(), mob);
				MOBS.remove(entry.getKey());
				it.remove();
				continue;
			}
			// 实体在别的维度：由那个维度的 tick 事件负责它
			if (mob.level() != level)
				continue;
			bar.setProgress(Math.max(0.0F, Math.min(1.0F,
					mob.getHealth() / mob.getMaxHealth())));
			for (net.minecraft.server.level.ServerPlayer player : level.players()) {
				if (player.distanceToSqr(mob) <= TRACK_RANGE_SQR)
					bar.addPlayer(player);
				else
					bar.removePlayer(player);
			}
		}
	}

	private static void goetyCall(String method, java.util.UUID barId, net.minecraft.world.entity.Mob mob) {
		try {
			Class<?> clazz = Class.forName("com.Polarice3.Goety.client.events.BossBarEvent");
			java.lang.reflect.Method m = clazz.getMethod(method,
					java.util.UUID.class, net.minecraft.world.entity.Mob.class);
			m.invoke(null, barId, mob);
		} catch (Throwable ignored) {
		}
	}

	/** 宽容入口：任何实体都能传，非 Mob 静默跳过 */
	public static void register(net.minecraft.world.entity.Entity entity) {
		if (entity instanceof net.minecraft.world.entity.Mob mob)
			register(mob);
	}

	/** 实时摘条：立刻从内存表移除 + 清标签（存档重进也不会复活） */
	public static void unregister(net.minecraft.world.entity.Entity entity) {
		if (entity instanceof net.minecraft.world.entity.Mob mob) {
			mob.getPersistentData().remove(TAG);
			net.minecraft.server.level.ServerBossEvent bar = BARS.remove(mob.getUUID());
			MOBS.remove(mob.getUUID());
			if (bar != null) {
				bar.removeAllPlayers();
				goetyCall("removeBossBar", bar.getId(), mob);
			}
		}
	}

}
