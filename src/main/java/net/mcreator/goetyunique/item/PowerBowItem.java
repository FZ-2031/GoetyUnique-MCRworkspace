package net.mcreator.goetyunique.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;

import net.mcreator.goetyunique.procedures.GUItemLoresProcedure;

import java.util.List;

public class PowerBowItem extends BowItem {
    // 无参构造：在这里直接设置耐久500，解决没有耐久条
    public PowerBowItem() {
        super(new Item.Properties().durability(260).rarity(Rarity.COMMON));
    }

    public PowerBowItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public int getEnchantmentValue() {
        return 15;
    }

    @Override
    public void appendHoverText(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, level, list, flag);
        Entity entity = itemstack.getEntityRepresentation();
        String hoverText = GUItemLoresProcedure.execute(itemstack);
        if (hoverText != null) {
            for (String line : hoverText.split("\n")) {
                list.add(Component.literal(line));
            }
        }
    }
}
