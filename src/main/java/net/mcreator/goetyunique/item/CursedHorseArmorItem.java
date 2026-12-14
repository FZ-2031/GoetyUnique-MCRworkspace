package net.mcreator.goetyunique.item;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.HorseArmorItem;
import net.minecraft.world.item.Item;

public class CursedHorseArmorItem extends HorseArmorItem {
	public CursedHorseArmorItem() {
		super(11, "cursedhorsearmor", new Item.Properties().stacksTo(1));
	}

	@Override
	public ResourceLocation getTexture() {
		return new ResourceLocation("goety_unique", "textures/entities/cursedhorsearmor.png");
	}
}
