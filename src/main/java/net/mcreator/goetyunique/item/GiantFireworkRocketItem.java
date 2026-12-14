
package net.mcreator.goetyunique.item;

import net.mcreator.goetyunique.entity.GiantFireworkEntity;
import net.mcreator.goetyunique.init.GoetyUniqueModEntities;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

public class GiantFireworkRocketItem extends ArrowItem {

    public GiantFireworkRocketItem() {
        super(new Item.Properties().stacksTo(4).rarity(Rarity.UNCOMMON));
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public boolean isFoil(ItemStack stack) { return true; }

    @Override
    public AbstractArrow createArrow(Level level, ItemStack stack, LivingEntity shooter) {
        return new GiantFireworkEntity(GoetyUniqueModEntities.GIANT_FIREWORK.get(), shooter, level);
    }
}
