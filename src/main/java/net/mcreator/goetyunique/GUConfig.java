package net.mcreator.goetyunique;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraftforge.fml.loading.FMLPaths;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * 模组配置：config/goety_unique.json
 * 首次运行自动生成；玩家手改文件后重启游戏（或命令里调 GUConfig.reload()）生效。
 */
public class GUConfig {

    // ===== 可调参数 =====

    /**
     * Naturally spawned raid captains with "goety_unique:raid_captain_capable_illagers"
     * tag have a chance of becoming mini-bosses with a squad of random servants.
     * For the nearest player, every time he/she gains soul energy for this amount,
     * the chance increases by 1%. (1-1000, default 400)
     */
    public static int raidCaptainPromotionSoulRate = 400;

    /**
     * The promotion chance cap in percent (0-100, default 75).
     * The chance gained from soul energy can never exceed this value.
     */
    public static int promotionChanceCap = 75;

    /**
     * Promoted raid captains will spawn illager servants with the amount
     * within the two numbers. (1-16, defaults 4 and 6)
     */
    public static int raidCaptainServantLowerLimit = 4;

    /**
     * Promoted raid captains will spawn illager servants with the amount
     * within the two numbers. (1-16, defaults 4 and 6)
     */
    public static int raidCaptainServantCap = 6;

    // ===== 加载机制 =====

    private static final Path FILE =
            FMLPaths.CONFIGDIR.get().resolve("goety_unique.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    /** 类首次被使用时自动加载/生成配置文件 */
    static {
        reload();
    }

    public static void reload() {
        try {
            if (Files.notExists(FILE)) {
                Files.writeString(FILE, GSON.toJson(defaultFile()));
                return;
            }
            String content = Files.readString(FILE);
            FileData loaded = GSON.fromJson(content, FileData.class);
            if (loaded != null) {
                raidCaptainPromotionSoulRate = clamp(loaded.RaidCaptainPromotionSoulRate, 1, 1000);
                promotionChanceCap = clamp(loaded.PromotionChanceCap, 0, 100);
                raidCaptainServantLowerLimit = clamp(loaded.RaidCaptainServantLowerLimit, 1, 16);
                raidCaptainServantCap = clamp(loaded.RaidCaptainServantCap, 1, 16);
            }
        } catch (Exception ignored) {
            // 配置缺失/损坏时保持代码默认值，不崩游戏
        }
    }

    private static int clamp(int v, int min, int max) {
        return Math.max(min, Math.min(max, v));
    }

    /** 写入磁盘的文件结构：每个参数一条注释 + 参数本体 */
    private static FileData defaultFile() {
        FileData d = new FileData();
        d._comment_RaidCaptainPromotionSoulRate = "Naturally spawned raid captains with "
                + "\"goety_unique:raid_captain_capable_illagers\" tag have a chance of becoming "
                + "mini-bosses with a squad of random servants. For the nearest player, every time "
                + "he/she gains soul energy for this amount, the chance increases by 1%. "
                + "(1-1000, default 400. Example: 400 means 10000 soul energy = 25%, 40000+ = 100%)";
        d._comment_PromotionChanceCap = "The promotion chance cap in percent (0-100, default 75). "
                + "The chance gained from soul energy can never exceed this value.";
        d._comment_RaidCaptainServantLimits = "RaidCaptainServantLowerLimit & RaidCaptainServantCap: "
                + "Promoted raid captains will spawn illager servants with the amount within "
                + "the two numbers. (1-16, defaults 4 and 6)";
        d.RaidCaptainPromotionSoulRate = 400;
        d.PromotionChanceCap = 75;
        d.RaidCaptainServantLowerLimit = 4;
        d.RaidCaptainServantCap = 6;
        return d;
    }

    /** JSON 文件的字段映射（字段名 = 文件里的键名，声明顺序 = 文件里的排列顺序） */
    private static class FileData {
        String _comment_RaidCaptainPromotionSoulRate;
        int RaidCaptainPromotionSoulRate = 400;
        String _comment_PromotionChanceCap;
        int PromotionChanceCap = 75;
        String _comment_RaidCaptainServantLimits;
        int RaidCaptainServantLowerLimit = 4;
        int RaidCaptainServantCap = 6;
    }
}
