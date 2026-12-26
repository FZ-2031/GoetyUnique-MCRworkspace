package net.mcreator.goetyunique.item;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.AxeItem;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;


public class WhirlwindAxeItem extends AxeItem {
	public WhirlwindAxeItem() {
		super(new Tier() {
			public int getUses() {
				return 100;
			}

			public float getSpeed() {
				return 4f;
			}

			public float getAttackDamageBonus() {
				return 6f;
			}

			public int getLevel() {
				return 3;
			}

			public int getEnchantmentValue() {
				return 20;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(Items.IRON_INGOT));
			}
		}, 1, -2.8f, new Item.Properties());
	}
		
	@Override
	public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
		super.inventoryTick(stack, level, entity, slot, selected);
		if (selected && !level.isClientSide() && entity instanceof LivingEntity) {
			LivingEntity _liv = (LivingEntity) entity;
		    MobEffect _swirl = ForgeRegistries.MOB_EFFECTS.getValue(new ResourceLocation("goety:swirling"));
				if (_swirl != null) {
					int _amp = stack.getEnchantmentLevel(GoetyUniqueModEnchantments.REINFORCEMENT.get());
					_liv.addEffect(new MobEffectInstance(_swirl, 2, _amp));
				}
			
		}
	}


	}
