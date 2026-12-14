package net.mcreator.goetyunique;

import com.Polarice3.Goety.utils.SEHelper;
import net.minecraft.world.entity.player.Player;

/**
 * Goety 灵魂能量桥接类。
 * 铁律：所有 Goety 类型只许出现在方法体内（惰性解析）；
 * 调用处必须先用 ModList.get().isLoaded("goety") 把门。
 * dev 无 Goety 时这个类永远不加载，走 fallback。
 */
public class GetSouls {

	/** 读取灵魂能量（走 SEHelper 封装，缺 capability 时兜底返回 0） */
	public static int getSoulEnergy(Player player) {
		return SEHelper.getSESouls(player);
	}

	/**
	 * 尝试扣减灵魂能量（折后价）：够就扣并返回 true，不够分文不取返回 false。
	 * 内部自动应用护甲灵魂折扣、触发 Goety 的 Soul loss 事件并同步客户端。
	 */
	public static boolean tryConsumeSoulEnergy(Player player, double amount) {
		int realCost = Math.round((float) (amount * SEHelper.soulDiscount(player)));
		if (SEHelper.getSESouls(player) >= realCost) {
			return SEHelper.decreaseSESouls(player, realCost);
		}
		return false;
	}

	/** 增加灵魂能量（同样走事件与同步） */
	public static boolean addSoulEnergy(Player player, int amount) {
		return SEHelper.increaseSESouls(player, amount);
	}
}
