package net.mcreator.goetyunique.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.MobSpawnEvent;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.tags.TagKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.mcreator.goetyunique.GUConfig;
import javax.annotation.Nullable;
import java.util.ArrayList;

@Mod.EventBusSubscriber
public class GUCaptainNaturalSpawnPromotionProcedure {

    @SubscribeEvent
    public static void onEntitySpawned(MobSpawnEvent.FinalizeSpawn event) {
        execute(event, event.getLevel(), event.getEntity());
    }

    public static void execute(LevelAccessor world, Entity entity) {
        execute(null, world, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
        if (entity == null)
            return;
        Entity closest_player = null;
        double closest_player_distance = 0;
        double get_distance = 0;
        double closest_player_soul = 0;
        MobSpawnType _spawnReason = event instanceof MobSpawnEvent.FinalizeSpawn _fs ? _fs.getSpawnType() : null;
        if (entity instanceof Raider _raider && _raider.isPatrolLeader()) {
            if (entity.getType().is(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.parse("goety_unique:raid_captain_capable_illagers")))) {
                if (_spawnReason == MobSpawnType.NATURAL || _spawnReason == MobSpawnType.PATROL || _spawnReason == MobSpawnType.EVENT) {
                    closest_player_distance = 60000000 * Math.sqrt(2);
                    for (Entity entityiterator : new ArrayList<>(world.players())) {
                        get_distance = Math.sqrt(Math.pow(entityiterator.getX() - entity.getX(), 2) + Math.pow(entity.getZ() - entityiterator.getZ(), 2));
                        if (get_distance <= closest_player_distance) {
                            closest_player = entityiterator;
                            closest_player_distance = get_distance;
                        }
                    }
                    if (closest_player != null) {
                        closest_player_soul = com.Polarice3.Goety.utils.SEHelper.getSoulAmountInt((Player) closest_player);
                        if (Math.random() <= 0.01 * Math.min(Math.floor(closest_player_soul / GUConfig.raidCaptainPromotionSoulRate), GUConfig.promotionChanceCap)) {
                            GURaidCaptainPromotionProcedure.execute((Level) world, entity);
                        }
                    }
                }
            }
        }
    }
}
