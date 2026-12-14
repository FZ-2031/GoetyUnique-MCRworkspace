package net.mcreator.goetyunique.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.InteractionHand;
import net.minecraft.network.chat.Component;

import net.mcreator.goetyunique.procedures.ElitePowerBowOverchargeProcedure;
import net.mcreator.goetyunique.procedures.GUItemLoresProcedure;

import java.util.List;

public class ElitePowerBowItem extends BowItem {
    public ElitePowerBowItem() {
        super(new Item.Properties().durability(520).rarity(Rarity.EPIC));
    }

    @Override
    public int getEnchantmentValue() {
        return 25;
    }

    @Override
    public int getUseDuration(ItemStack itemstack) {
        return 72000;
    }

    @Override
    public void appendHoverText(ItemStack itemstack, Level level, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, level, list, flag);
        // lore不需要entity，调用无参execute()
        String hoverText = GUItemLoresProcedure.execute(itemstack);
        if (hoverText != null) {
            for (String line : hoverText.split("\n")) {
                list.add(Component.literal(line));
            }
        }
    }

    @Override
    public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
        super.inventoryTick(itemstack, world, entity, slot, selected);
        if (selected) {
            // Overcharge需要 Entity + ItemStack 两个参数
            ElitePowerBowOverchargeProcedure.execute(world, entity, itemstack);
        }
    }
}
