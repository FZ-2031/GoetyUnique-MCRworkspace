package net.mcreator.goetyunique.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.UUID;

public class CloseRangerItem extends CrossbowItem {

	/* 主手属性：攻击速度保持 -2.4（= 1.6），另加 +3 攻击伤害 */
	private static final UUID ATTACK_SPEED_UUID = UUID.fromString("8F6E1B2C-3D4A-4E5F-9A8B-7C6D5E4F3A21");
	private static final UUID ATTACK_DAMAGE_UUID = UUID.fromString("C9A7D3E1-2B4F-4C6A-8D5E-1F0A9B8C7D6E");

	public CloseRangerItem() {
		super(new Item.Properties().durability(600));
		DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> CloseRangerItem::registerItemProperties);
	}

	@Override
	public int getEnchantmentValue() {
		return 20;
	}

	/* 主手持有时：攻击速度 1.6（基础 4.0 - 2.4）+ 3 点攻击伤害 */
	@Override
	public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
		if (slot == EquipmentSlot.MAINHAND) {
			ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
			builder.put(Attributes.ATTACK_SPEED,
					new AttributeModifier(ATTACK_SPEED_UUID, "Weapon modifier", -2.6D, AttributeModifier.Operation.ADDITION));
			builder.put(Attributes.ATTACK_DAMAGE,
					new AttributeModifier(ATTACK_DAMAGE_UUID, "Weapon modifier", 3.0D, AttributeModifier.Operation.ADDITION));
			return builder.build();
		}
		return super.getDefaultAttributeModifiers(slot);
	}

	/* 允许附魔 锋利 / 亡灵杀手 / 节肢杀手
	 * reinforcement 不在这里识别——在附魔编辑界面里让该附魔支持本物品 */
	@Override
	public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
		return super.canApplyAtEnchantingTable(stack, enchantment)
				|| enchantment == Enchantments.SHARPNESS;
	}

	/* 主手持有：每刻按附魔等级施加对应效果，持续 2 刻 */
	@Override
	public void inventoryTick(ItemStack itemstack, Level level, Entity entity, int slot, boolean selected) {
		super.inventoryTick(itemstack, level, entity, slot, selected);
		if (!level.isClientSide() && entity instanceof LivingEntity living
				&& living.getMainHandItem() == itemstack) {
			int sharpness = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.SHARPNESS, itemstack);
			if (sharpness > 0) {
				applyEffect(living, "rallied", sharpness * 2);
			}
		}
	}

	private static void applyEffect(LivingEntity living, String path, int level) {
		MobEffect effect = ForgeRegistries.MOB_EFFECTS.getValue(ResourceLocation.parse("goety:" + path));
		if (effect != null) {
			living.addEffect(new MobEffectInstance(effect, 2, level - 1));
		}
	}

	/* 蓄力/装填动画谓词（照抄原版弩，需在客户端注册到本物品） */
	@OnlyIn(Dist.CLIENT)
	private static void registerItemProperties() {
		Item item = ForgeRegistries.ITEMS.getValue(ResourceLocation.parse("goetyunique:closeranger"));

		ItemProperties.register(item, new ResourceLocation("charged"),
				(stack, level, entity, seed) -> CrossbowItem.isCharged(stack) ? 1.0F : 0.0F);

		ItemProperties.register(item, new ResourceLocation("firework"),
				(stack, level, entity, seed) -> stack.is(Items.FIREWORK_ROCKET)
						&& CrossbowItem.isCharged(stack) ? 1.0F : 0.0F);

		ItemProperties.register(item, new ResourceLocation("pull"),
				(stack, level, entity, seed) -> {
					if (entity == null) {
						return 0.0F;
					}
					return CrossbowItem.isCharged(stack) ? 0.0F
							: (float) (stack.getUseDuration() - entity.getUseItemRemainingTicks())
							/ (float) CrossbowItem.getChargeDuration(stack);
				});
	}
}
