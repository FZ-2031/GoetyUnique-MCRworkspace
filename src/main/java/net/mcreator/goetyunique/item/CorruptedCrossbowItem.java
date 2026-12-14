package net.mcreator.goetyunique.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;

import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraft.client.model.HumanoidModel;

import java.util.function.Consumer;

import net.mcreator.goetyunique.procedures.CorruptedCrossbowChargeBeamsProcedure;
import net.mcreator.goetyunique.procedures.CorruptedCrossbowFireProcedure;

public class CorruptedCrossbowItem extends CrossbowItem {
	public CorruptedCrossbowItem() {
		super(new Item.Properties().durability(600).fireResistant().rarity(Rarity.EPIC));
	}

	// 客户端手持姿态：装满 = 持弩姿势，蓄力中 = 拉弩姿势（原版只认 Items.CROSSBOW，自定义弩要在这里补）
	@Override
	public void initializeClient(Consumer<IClientItemExtensions> consumer) {
		consumer.accept(new IClientItemExtensions() {
			@Override
			public HumanoidModel.ArmPose getArmPose(LivingEntity entityLiving, InteractionHand hand, ItemStack itemStack) {
				if (CrossbowItem.isCharged(itemStack)) {
					return HumanoidModel.ArmPose.CROSSBOW_HOLD;
				}
				if (entityLiving.isUsingItem() && entityLiving.getUsedItemHand() == hand && entityLiving.getUseItem() == itemStack) {
					return HumanoidModel.ArmPose.CROSSBOW_CHARGE;
				}
				return HumanoidModel.ArmPose.EMPTY;
			}
		});
	}

	// 发射：charged 状态下右键。必须在 super.use() 之前放光束——super 会射原版箭并清掉 Charged
	@Override
	public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
		ItemStack itemstack = entity.getItemInHand(hand);
		if (!world.isClientSide() && CrossbowItem.isCharged(itemstack)) {
			// 流程加了播放音效后新增 world/x/y/z 依赖；参数顺序以生成文件里 execute 的签名为准
			CorruptedCrossbowFireProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ(), entity, itemstack);
		}
		return super.use(world, entity, hand);
	}

	// 装填：先让原版完成弹药装载并置 Charged，再按灵魂结算本次储存的光束数
	@Override
	public void releaseUsing(ItemStack itemstack, Level world, LivingEntity entity, int time) {
		super.releaseUsing(itemstack, world, entity, time);
		if (!world.isClientSide() && entity instanceof Player && CrossbowItem.isCharged(itemstack)) {
			CorruptedCrossbowChargeBeamsProcedure.execute(entity, itemstack);
		}
	}
}
