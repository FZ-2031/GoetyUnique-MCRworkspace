package net.mcreator.goetyunique.client.model;

import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

// Made with Blockbench 5.2.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class Modelgrave_golem<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("goety_unique", "modelgrave_golem"), "main");
	public final ModelPart golem;
	public final ModelPart upper;
	public final ModelPart body;
	public final ModelPart monolith2;
	public final ModelPart monolith;
	public final ModelPart lantern1;
	public final ModelPart lantern2;
	public final ModelPart head;
	public final ModelPart top;
	public final ModelPart bottom;
	public final ModelPart left_arm;
	public final ModelPart left_shoulder;
	public final ModelPart left_middle;
	public final ModelPart left_hand;
	public final ModelPart left_shoulder_lower;
	public final ModelPart left_shoulder_lower_stairs;
	public final ModelPart bone5;
	public final ModelPart bone6;
	public final ModelPart right_arm2;
	public final ModelPart right_shoulder2;
	public final ModelPart right_middle2;
	public final ModelPart right_hand2;
	public final ModelPart right_shoulder_lower;
	public final ModelPart right_shoulder_lower_stairs;
	public final ModelPart bone;
	public final ModelPart bone2;
	public final ModelPart pelvis;
	public final ModelPart left_leg2;
	public final ModelPart right_leg;

	public Modelgrave_golem(ModelPart root) {
		this.golem = root.getChild("golem");
		this.upper = this.golem.getChild("upper");
		this.body = this.upper.getChild("body");
		this.monolith2 = this.body.getChild("monolith2");
		this.monolith = this.monolith2.getChild("monolith");
		this.lantern1 = this.body.getChild("lantern1");
		this.lantern2 = this.body.getChild("lantern2");
		this.head = this.upper.getChild("head");
		this.top = this.head.getChild("top");
		this.bottom = this.head.getChild("bottom");
		this.left_arm = this.upper.getChild("left_arm");
		this.left_shoulder = this.left_arm.getChild("left_shoulder");
		this.left_middle = this.left_shoulder.getChild("left_middle");
		this.left_hand = this.left_middle.getChild("left_hand");
		this.left_shoulder_lower = this.left_shoulder.getChild("left_shoulder_lower");
		this.left_shoulder_lower_stairs = this.left_shoulder_lower.getChild("left_shoulder_lower_stairs");
		this.bone5 = this.left_shoulder_lower_stairs.getChild("bone5");
		this.bone6 = this.left_shoulder_lower_stairs.getChild("bone6");
		this.right_arm2 = this.upper.getChild("right_arm2");
		this.right_shoulder2 = this.right_arm2.getChild("right_shoulder2");
		this.right_middle2 = this.right_shoulder2.getChild("right_middle2");
		this.right_hand2 = this.right_middle2.getChild("right_hand2");
		this.right_shoulder_lower = this.right_shoulder2.getChild("right_shoulder_lower");
		this.right_shoulder_lower_stairs = this.right_shoulder_lower.getChild("right_shoulder_lower_stairs");
		this.bone = this.right_shoulder_lower_stairs.getChild("bone");
		this.bone2 = this.right_shoulder_lower_stairs.getChild("bone2");
		this.pelvis = this.golem.getChild("pelvis");
		this.left_leg2 = this.golem.getChild("left_leg2");
		this.right_leg = this.golem.getChild("right_leg");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition golem = partdefinition.addOrReplaceChild("golem", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
		PartDefinition upper = golem.addOrReplaceChild("upper", CubeListBuilder.create(), PartPose.offset(0.0F, -25.5F, 0.0F));
		PartDefinition body = upper.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-22.5F, -60.0F, -12.0F, 45.0F, 33.0F, 24.0F, new CubeDeformation(0.0F)).texOffs(261, 0)
				.addBox(-8.5F, -58.0F, 12.0F, 17.0F, 27.0F, 9.0F, new CubeDeformation(0.0F)).texOffs(430, 58).addBox(-8.0F, -49.0F, 11.0F, 16.0F, 16.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, 25.5F, 0.0F, 0.0F, 3.1416F, 0.0F));
		PartDefinition monolith2 = body.addOrReplaceChild("monolith2", CubeListBuilder.create(), PartPose.offset(0.0F, -60.0F, 7.0F));
		PartDefinition monolith = monolith2.addOrReplaceChild("monolith",
				CubeListBuilder.create().texOffs(479, 58).addBox(-2.5F, -20.0F, -2.25F, 5.0F, 20.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 87).addBox(4.5F, -20.0F, -2.25F, 3.0F, 20.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(167, 87)
						.addBox(2.0F, -18.0F, -1.625F, 3.0F, 18.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 87).addBox(-8.0F, -20.0F, -2.25F, 3.0F, 20.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(167, 87)
						.addBox(-5.5F, -18.0F, -1.625F, 3.0F, 18.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition lantern1 = body.addOrReplaceChild("lantern1",
				CubeListBuilder.create().texOffs(384, 128).addBox(-3.055F, -6.5F, 1.5F, 1.4734F, 6.5F, 5.0F, new CubeDeformation(0.0F)).texOffs(412, 128).addBox(-5.055F, -8.0F, 1.5816F, 2.0F, 6.0F, 4.9184F, new CubeDeformation(0.0F))
						.texOffs(442, 128).addBox(-6.5285F, -10.5F, 1.5F, 4.9469F, 5.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(484, 128).addBox(-6.5285F, -10.5F, 4.0F, 1.4735F, 6.5F, 2.5F, new CubeDeformation(0.0F)).texOffs(484, 138)
						.addBox(-6.5285F, -3.0F, 1.5F, 4.9469F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(502, 128).addBox(-6.5285F, -10.5F, 1.5F, 1.4735F, 5.0F, 2.5F, new CubeDeformation(0.0F)).texOffs(463, 139)
						.addBox(-5.055F, -10.5F, 1.5F, 3.4734F, 2.5F, 5.0F, new CubeDeformation(0.0F)).texOffs(384, 141).addBox(-5.055F, -7.5F, 1.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(399, 141)
						.addBox(-6.5285F, -11.5F, 1.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(481, 147).addBox(-1.5816F, -11.5F, 1.5F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(439, 148)
						.addBox(-6.5285F, -2.0F, 3.0F, 3.4735F, 2.0F, 3.5F, new CubeDeformation(0.0F)).texOffs(454, 148).addBox(-6.5285F, -2.0F, 3.0F, 1.4735F, 2.0F, 3.5F, new CubeDeformation(0.0F)).texOffs(465, 148)
						.addBox(-5.055F, -10.5F, 1.5F, 3.4734F, 3.0F, 2.5F, new CubeDeformation(0.0F)).texOffs(491, 154).addBox(-5.055F, -5.5F, 1.5F, 3.4734F, 2.5F, 2.5F, new CubeDeformation(0.0F)).texOffs(384, 155)
						.addBox(-6.5285F, -10.5F, 1.5F, 4.9469F, 0.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(505, 137).addBox(-6.5285F, -3.0F, 1.5F, 1.4735F, 3.0F, 1.5F, new CubeDeformation(0.0F)).texOffs(405, 156)
						.addBox(-5.055F, -3.0F, 3.0F, 3.4635F, 1.0F, 3.5F, new CubeDeformation(0.0F)).texOffs(468, 155).addBox(-6.5285F, -5.5F, 4.0F, 1.4735F, 1.5F, 2.5F, new CubeDeformation(0.0F)).texOffs(420, 156)
						.addBox(-3.055F, -9.0F, 1.5F, 1.4734F, 1.5F, 2.5F, new CubeDeformation(0.0F)).texOffs(468, 160).addBox(-1.5816F, -10.5F, 4.0F, 0.0F, 1.5F, 2.5F, new CubeDeformation(0.0F)).texOffs(475, 161)
						.addBox(-5.055F, -6.5F, 1.5F, 3.4734F, 3.5F, 0.0816F, new CubeDeformation(0.0F)).texOffs(393, 162).addBox(-5.055F, -4.0F, 4.0F, 3.4635F, 1.0F, 2.5F, new CubeDeformation(0.0F)).texOffs(481, 139)
						.addBox(-1.665F, -13.0F, 1.5F, 0.0F, 2.5F, 0.5F, new CubeDeformation(0.0F)).texOffs(505, 143).addBox(-3.055F, -9.0F, 4.0F, 0.0F, 1.5F, 1.0F, new CubeDeformation(0.0F)).texOffs(484, 161)
						.addBox(-3.055F, -9.0F, 5.0F, 1.4734F, 1.0F, 1.5F, new CubeDeformation(0.0F)).texOffs(434, 149).addBox(-1.665F, -12.0F, 3.0F, 0.0F, 1.0F, 1.5F, new CubeDeformation(0.0F)).texOffs(508, 147)
						.addBox(-1.665F, -12.5F, 5.0F, 0.0F, 1.5F, 1.0F, new CubeDeformation(0.0F)).texOffs(481, 143).addBox(-6.445F, -13.0F, 3.5F, 0.0F, 2.0F, 0.5F, new CubeDeformation(0.0F)).texOffs(456, 162)
						.addBox(-6.5285F, -3.0F, 1.665F, 1.4735F, 1.0F, 1.335F, new CubeDeformation(0.0F)).texOffs(463, 162).addBox(-3.055F, -8.0F, 5.0F, 0.0F, 0.5F, 1.5F, new CubeDeformation(0.0F)).texOffs(439, 144)
						.addBox(-6.5285F, -12.5F, 1.5915F, 0.9734F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(508, 151).addBox(-6.445F, -11.5F, 5.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(478, 148)
						.addBox(-3.055F, -13.0F, 1.5915F, 0.4999F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(506, 164).addBox(-6.445F, -13.0F, 5.5F, 0.0F, 1.5F, 0.5F, new CubeDeformation(0.0F)).texOffs(422, 166)
						.addBox(-6.445F, -12.0F, 1.5915F, 0.0F, 1.0F, 0.9937F, new CubeDeformation(0.0F)).texOffs(430, 166).addBox(-1.665F, -11.5F, 2.0F, 0.0F, 1.0F, 0.5F, new CubeDeformation(0.0F)).texOffs(433, 166)
						.addBox(-2.5551F, -12.0F, 1.5915F, 0.5F, 1.5F, 0.0F, new CubeDeformation(0.0F)).texOffs(436, 166).addBox(-4.0551F, -12.5F, 6.4165F, 0.5F, 1.5F, 0.0F, new CubeDeformation(0.0F)).texOffs(439, 166)
						.addBox(-6.445F, -12.0F, 4.0F, 0.0F, 1.0F, 0.5F, new CubeDeformation(0.0F)).texOffs(442, 166).addBox(-1.665F, -13.0F, 3.5F, 0.0F, 1.0F, 0.5F, new CubeDeformation(0.0F)).texOffs(445, 166)
						.addBox(-3.5551F, -13.5F, 1.5915F, 0.5001F, 1.5F, 0.0F, new CubeDeformation(0.0F)).texOffs(448, 166).addBox(-6.445F, -13.0F, 2.5852F, 0.0F, 1.0F, 0.5F, new CubeDeformation(0.0F)).texOffs(451, 166)
						.addBox(-1.665F, -13.0F, 5.5F, 0.0F, 0.5F, 1.0F, new CubeDeformation(0.0F)).texOffs(384, 167).addBox(-3.055F, -9.0F, 4.0F, 1.4734F, 0.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(390, 167)
						.addBox(-6.5285F, -11.5F, 1.5F, 4.9469F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(401, 167).addBox(-6.5285F, -11.5F, 6.5F, 4.9469F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(501, 166)
						.addBox(-3.055F, -11.5F, 6.4165F, 1.4734F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(478, 152).addBox(-1.665F, -11.0F, 5.5F, 0.0F, 0.5F, 0.5F, new CubeDeformation(0.0F)).texOffs(412, 167)
						.addBox(-5.055F, -12.0F, 1.5915F, 0.9999F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(505, 167).addBox(-6.0551F, -12.0F, 6.4165F, 1.0001F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(416, 167)
						.addBox(-2.5551F, -12.5F, 6.4165F, 0.5F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(470, 168).addBox(-5.055F, -13.0F, 1.5915F, 0.5F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(484, 168)
						.addBox(-6.5285F, -13.0F, 6.4165F, 0.9734F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(434, 153).addBox(-6.445F, -12.5F, 2.0852F, 0.0F, 0.5F, 0.5F, new CubeDeformation(0.0F)).texOffs(509, 168)
						.addBox(-1.665F, -13.5F, 6.0F, 0.0F, 0.5F, 0.5F, new CubeDeformation(0.0F)).texOffs(487, 169).addBox(-7.0551F, -13.0F, 1.5915F, 1.0F, 0.5F, 0.0F, new CubeDeformation(0.0F)).texOffs(437, 153)
						.addBox(-6.5285F, -13.5F, 6.4165F, 0.4734F, 0.5F, 0.0F, new CubeDeformation(0.0F)).texOffs(491, 169).addBox(-7.0551F, -13.5F, 1.5915F, 0.5266F, 0.5F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offset(-11.0F, -60.0F, 1.0F));
		PartDefinition lantern2 = body.addOrReplaceChild("lantern2",
				CubeListBuilder.create().texOffs(398, 128).addBox(0.9939F, 2.7716F, -2.4596F, 1.4734F, 6.5F, 5.0F, new CubeDeformation(0.0F)).texOffs(427, 128).addBox(-1.0061F, 1.2716F, -2.378F, 2.0F, 6.0F, 4.9184F, new CubeDeformation(0.0F))
						.texOffs(463, 128).addBox(-2.4796F, -1.2284F, -2.4596F, 4.9469F, 5.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(493, 128).addBox(-2.4796F, -1.2284F, 0.0404F, 1.4735F, 6.5F, 2.5F, new CubeDeformation(0.0F)).texOffs(442, 139)
						.addBox(-2.4796F, 6.2716F, -2.4596F, 4.9469F, 3.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(412, 140).addBox(-2.4796F, -1.2284F, -2.4596F, 1.4735F, 5.0F, 2.5F, new CubeDeformation(0.0F)).texOffs(421, 140)
						.addBox(-1.0061F, -1.2284F, -2.4596F, 3.4734F, 2.5F, 5.0F, new CubeDeformation(0.0F)).texOffs(493, 147).addBox(-1.0061F, 1.7716F, -2.4596F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(384, 148)
						.addBox(-2.4796F, -2.2284F, -2.4596F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(396, 148).addBox(2.4673F, -2.2284F, -2.4596F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(408, 149)
						.addBox(-2.4796F, 7.2716F, -0.9596F, 3.4735F, 2.0F, 3.5F, new CubeDeformation(0.0F)).texOffs(423, 149).addBox(-2.4796F, 7.2716F, -0.9596F, 1.4735F, 2.0F, 3.5F, new CubeDeformation(0.0F)).texOffs(478, 154)
						.addBox(-1.0061F, -1.2284F, -2.4596F, 3.4734F, 3.0F, 2.5F, new CubeDeformation(0.0F)).texOffs(434, 155).addBox(-1.0061F, 3.7716F, -2.4596F, 3.4734F, 2.5F, 2.5F, new CubeDeformation(0.0F)).texOffs(447, 155)
						.addBox(-2.4796F, -1.2284F, -2.4596F, 4.9469F, 0.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(504, 154).addBox(-2.4796F, 6.2716F, -2.4596F, 1.4735F, 3.0F, 1.5F, new CubeDeformation(0.0F)).texOffs(491, 160)
						.addBox(-1.0061F, 6.2716F, -0.9596F, 3.4635F, 1.0F, 3.5F, new CubeDeformation(0.0F)).texOffs(420, 161).addBox(-2.4796F, 3.7716F, 0.0404F, 1.4735F, 1.5F, 2.5F, new CubeDeformation(0.0F)).texOffs(429, 161)
						.addBox(0.9939F, 0.2716F, -2.4596F, 1.4734F, 1.5F, 2.5F, new CubeDeformation(0.0F)).texOffs(438, 161).addBox(2.4673F, -1.2284F, 0.0404F, 0.0F, 1.5F, 2.5F, new CubeDeformation(0.0F)).texOffs(384, 162)
						.addBox(-1.0061F, 2.7716F, -2.4596F, 3.4734F, 3.5F, 0.0816F, new CubeDeformation(0.0F)).texOffs(406, 162).addBox(-1.0061F, 5.2716F, 0.0404F, 3.4635F, 1.0F, 2.5F, new CubeDeformation(0.0F)).texOffs(439, 140)
						.addBox(2.3839F, -3.7284F, -2.4596F, 0.0F, 2.5F, 0.5F, new CubeDeformation(0.0F)).texOffs(429, 156).addBox(0.9939F, 0.2716F, 0.0404F, 0.0F, 1.5F, 1.0F, new CubeDeformation(0.0F)).texOffs(445, 162)
						.addBox(0.9939F, 0.2716F, 1.0404F, 1.4734F, 1.0F, 1.5F, new CubeDeformation(0.0F)).texOffs(506, 160).addBox(2.3839F, -2.7284F, -0.9596F, 0.0F, 1.0F, 1.5F, new CubeDeformation(0.0F)).texOffs(452, 162)
						.addBox(2.3839F, -3.2284F, 1.0404F, 0.0F, 1.5F, 1.0F, new CubeDeformation(0.0F)).texOffs(509, 143).addBox(-2.3961F, -3.7284F, -0.4596F, 0.0F, 2.0F, 0.5F, new CubeDeformation(0.0F)).texOffs(463, 165)
						.addBox(-2.4796F, 6.2716F, -2.2946F, 1.4735F, 1.0F, 1.335F, new CubeDeformation(0.0F)).texOffs(470, 165).addBox(0.9939F, 1.2716F, 1.0404F, 0.0F, 0.5F, 1.5F, new CubeDeformation(0.0F)).texOffs(509, 164)
						.addBox(-2.4796F, -3.2284F, -2.3681F, 0.9734F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(484, 165).addBox(-2.3961F, -2.2284F, 1.0404F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(488, 165)
						.addBox(0.9939F, -3.7284F, -2.3681F, 0.4999F, 2.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(419, 166).addBox(-2.3961F, -3.7284F, 1.5404F, 0.0F, 1.5F, 0.5F, new CubeDeformation(0.0F)).texOffs(426, 166)
						.addBox(-2.3961F, -2.7284F, -2.3681F, 0.0F, 1.0F, 0.9937F, new CubeDeformation(0.0F)).texOffs(455, 166).addBox(2.3839F, -2.2284F, -1.9596F, 0.0F, 1.0F, 0.5F, new CubeDeformation(0.0F)).texOffs(458, 166)
						.addBox(1.4938F, -2.7284F, -2.3681F, 0.5F, 1.5F, 0.0F, new CubeDeformation(0.0F)).texOffs(475, 166).addBox(-0.0062F, -3.2284F, 2.4569F, 0.5F, 1.5F, 0.0F, new CubeDeformation(0.0F)).texOffs(478, 166)
						.addBox(-2.3961F, -2.7284F, 0.0404F, 0.0F, 1.0F, 0.5F, new CubeDeformation(0.0F)).texOffs(481, 166).addBox(2.3839F, -3.7284F, -0.4596F, 0.0F, 1.0F, 0.5F, new CubeDeformation(0.0F)).texOffs(491, 166)
						.addBox(0.4938F, -4.2284F, -2.3681F, 0.5001F, 1.5F, 0.0F, new CubeDeformation(0.0F)).texOffs(494, 166).addBox(-2.3961F, -3.7284F, -1.3744F, 0.0F, 1.0F, 0.5F, new CubeDeformation(0.0F)).texOffs(497, 166)
						.addBox(2.3839F, -3.7284F, 1.5404F, 0.0F, 0.5F, 1.0F, new CubeDeformation(0.0F)).texOffs(419, 169).addBox(0.9939F, 0.2716F, 0.0404F, 1.4734F, 0.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(425, 169)
						.addBox(-2.4796F, -2.2284F, -2.4596F, 4.9469F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(436, 169).addBox(-2.4796F, -2.2284F, 2.5404F, 4.9469F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(447, 169)
						.addBox(0.9939F, -2.2284F, 2.4569F, 1.4734F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(451, 169).addBox(2.3839F, -1.7284F, 1.5404F, 0.0F, 0.5F, 0.5F, new CubeDeformation(0.0F)).texOffs(454, 169)
						.addBox(-1.0061F, -2.7284F, -2.3681F, 0.9999F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(458, 169).addBox(-2.0062F, -2.7284F, 2.4569F, 1.0001F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(462, 169)
						.addBox(1.4938F, -3.2284F, 2.4569F, 0.5F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(465, 169).addBox(-1.0061F, -3.7284F, -2.3681F, 0.5F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(473, 169)
						.addBox(-2.4796F, -3.7284F, 2.4569F, 0.9734F, 1.0F, 0.0F, new CubeDeformation(0.0F)).texOffs(476, 169).addBox(-2.3961F, -3.2284F, -1.8744F, 0.0F, 0.5F, 0.5F, new CubeDeformation(0.0F)).texOffs(479, 169)
						.addBox(2.3839F, -4.2284F, 2.0404F, 0.0F, 0.5F, 0.5F, new CubeDeformation(0.0F)).texOffs(494, 169).addBox(-3.0062F, -3.7284F, -2.3681F, 1.0F, 0.5F, 0.0F, new CubeDeformation(0.0F)).texOffs(461, 166)
						.addBox(-2.4796F, -4.2284F, 2.4569F, 0.4734F, 0.5F, 0.0F, new CubeDeformation(0.0F)).texOffs(498, 169).addBox(-3.0062F, -4.2284F, -2.3681F, 0.5266F, 0.5F, 0.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.9511F, -69.2716F, 4.9596F, 0.0F, 3.1416F, 0.0F));
		PartDefinition head = upper.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -19.5F, 10.5F, 0.0F, 3.1416F, 0.0F));
		PartDefinition top = head.addOrReplaceChild("top", CubeListBuilder.create().texOffs(118, 58).addBox(-8.0F, -15.0F, -13.5F, 16.0F, 16.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition bottom = head.addOrReplaceChild("bottom", CubeListBuilder.create().texOffs(214, 87).addBox(-8.0F, 0.0F, -13.5F, 16.0F, 3.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition left_arm = upper.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(-24.0F, -30.0F, 0.0F));
		PartDefinition right_hand_r1 = left_arm.addOrReplaceChild("right_hand_r1", CubeListBuilder.create().texOffs(175, 58).addBox(-9.0F, 7.0F, -9.0F, 18.0F, 7.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-10.5F, 19.5F, 0.0F, 0.0F, 0.0F, -3.1416F));
		PartDefinition left_shoulder = left_arm.addOrReplaceChild("left_shoulder", CubeListBuilder.create(), PartPose.offset(0.0F, 2.25F, 0.0F));
		PartDefinition left_middle = left_shoulder
				.addOrReplaceChild(
						"left_middle", CubeListBuilder.create().texOffs(125, 87).addBox(1.0F, -1.5F, 1.5F, 5.0F, 18.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(125, 87).addBox(1.0F, -1.5F, -6.0F, 5.0F, 18.0F, 5.0F, new CubeDeformation(0.0F))
								.texOffs(125, 87).addBox(-6.5F, -1.5F, -6.0F, 5.0F, 18.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(125, 87).addBox(-6.5F, -1.5F, 1.5F, 5.0F, 18.0F, 5.0F, new CubeDeformation(0.0F)),
						PartPose.offset(-10.5F, 9.75F, 0.0F));
		PartDefinition left_hand = left_middle.addOrReplaceChild("left_hand", CubeListBuilder.create().texOffs(395, 0).addBox(-9.0F, 0.0F, -9.0F, 18.0F, 15.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 13.5F, 0.0F));
		PartDefinition left_shoulder_lower = left_shoulder
				.addOrReplaceChild("left_shoulder_lower",
						CubeListBuilder.create().texOffs(314, 0).addBox(-4.5F, -7.0F, -8.6667F, 22.0F, 15.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(248, 58).addBox(-6.0F, 2.0F, -10.6667F, 23.0F, 2.0F, 22.0F, new CubeDeformation(0.0F))
								.texOffs(82, 87).addBox(10.0F, -11.0F, -9.0F, 2.0F, 4.0F, 19.0F, new CubeDeformation(0.0F)).texOffs(82, 87).addBox(3.0F, -11.0F, -9.0F, 2.0F, 4.0F, 19.0F, new CubeDeformation(0.0F)),
						PartPose.offset(-16.0F, -4.75F, -0.3333F));
		PartDefinition cube_r1 = left_shoulder_lower.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(271, 87).addBox(-1.0F, -2.0F, 4.0F, 2.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(14.0F, -9.0F, 9.0F, 0.0F, -1.5708F, 0.0F));
		PartDefinition left_shoulder_lower_stairs = left_shoulder_lower.addOrReplaceChild("left_shoulder_lower_stairs",
				CubeListBuilder.create().texOffs(59, 58).addBox(4.5F, -2.0F, -13.1667F, 3.0F, 2.0F, 26.0F, new CubeDeformation(0.0F)).texOffs(337, 87).addBox(3.5F, 0.0F, -11.1667F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(354, 87)
						.addBox(3.5F, 0.0F, 4.8333F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(371, 87).addBox(3.5F, 0.0F, -3.1667F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
		PartDefinition bone5 = left_shoulder_lower_stairs.addOrReplaceChild("bone5", CubeListBuilder.create().texOffs(258, 112).addBox(3.0833F, 0.3333F, -1.5F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(279, 112)
				.addBox(-7.9167F, 0.3333F, -1.5F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(0, 112).addBox(-7.9167F, -1.6667F, -1.5F, 22.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-9.5833F, -0.3333F, 10.3333F));
		PartDefinition bone6 = left_shoulder_lower_stairs.addOrReplaceChild("bone6", CubeListBuilder.create().texOffs(300, 112).addBox(3.0833F, 0.3333F, 0.5F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(321, 112)
				.addBox(-7.9167F, 0.3333F, 0.5F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(53, 112).addBox(-7.9167F, -1.6667F, -1.5F, 22.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-9.5833F, -0.3333F, -11.6667F));
		PartDefinition right_arm2 = upper.addOrReplaceChild("right_arm2", CubeListBuilder.create(), PartPose.offset(24.0F, -30.0F, 0.0F));
		PartDefinition right_hand_r2 = right_arm2.addOrReplaceChild("right_hand_r2", CubeListBuilder.create().texOffs(175, 58).addBox(-9.0F, 8.0F, -9.0F, 18.0F, 7.0F, 18.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(10.5F, 20.5F, 0.0F, 0.0F, 0.0F, -3.1416F));
		PartDefinition right_shoulder2 = right_arm2.addOrReplaceChild("right_shoulder2", CubeListBuilder.create(), PartPose.offset(0.0F, 2.25F, 0.0F));
		PartDefinition right_middle2 = right_shoulder2
				.addOrReplaceChild(
						"right_middle2", CubeListBuilder.create().texOffs(125, 87).addBox(1.5F, -1.5F, 1.5F, 5.0F, 18.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(146, 87).addBox(1.5F, -1.5F, -6.0F, 5.0F, 18.0F, 5.0F, new CubeDeformation(0.0F))
								.texOffs(125, 87).addBox(-6.0F, -1.5F, -6.0F, 5.0F, 18.0F, 5.0F, new CubeDeformation(0.0F)).texOffs(125, 87).addBox(-6.0F, -1.5F, 1.5F, 5.0F, 18.0F, 5.0F, new CubeDeformation(0.0F)),
						PartPose.offset(10.5F, 9.75F, 0.0F));
		PartDefinition right_hand2 = right_middle2.addOrReplaceChild("right_hand2", CubeListBuilder.create().texOffs(395, 0).addBox(-9.0F, 0.0F, -9.0F, 18.0F, 15.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 13.5F, 0.0F));
		PartDefinition right_shoulder_lower = right_shoulder2.addOrReplaceChild(
				"right_shoulder_lower", CubeListBuilder.create().texOffs(314, 0).addBox(-8.0F, -7.0F, -19.0F, 22.0F, 15.0F, 18.0F, new CubeDeformation(0.0F)).texOffs(339, 58).addBox(-7.5F, 2.0F, -21.0F, 23.0F, 2.0F, 22.0F, new CubeDeformation(0.0F))
						.texOffs(82, 87).addBox(4.5F, -11.0F, -19.3333F, 2.0F, 4.0F, 19.0F, new CubeDeformation(0.0F)).texOffs(82, 87).addBox(-2.5F, -11.0F, -19.3333F, 2.0F, 4.0F, 19.0F, new CubeDeformation(0.0F)),
				PartPose.offset(6.5F, -4.75F, 10.0F));
		PartDefinition cube_r2 = right_shoulder_lower.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(271, 87).addBox(-1.0F, -2.0F, 4.0F, 2.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(8.5F, -9.0F, -1.3333F, 0.0F, -1.5708F, 0.0F));
		PartDefinition right_shoulder_lower_stairs = right_shoulder_lower.addOrReplaceChild("right_shoulder_lower_stairs",
				CubeListBuilder.create().texOffs(0, 58).addBox(14.0F, -2.0F, -23.0F, 3.0F, 2.0F, 26.0F, new CubeDeformation(0.0F)).texOffs(286, 87).addBox(13.0F, 0.0F, -21.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(303, 87)
						.addBox(13.0F, 0.0F, -5.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(320, 87).addBox(13.0F, 0.0F, -13.0F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, -5.0F, 0.0F));
		PartDefinition bone = right_shoulder_lower_stairs.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(174, 112).addBox(3.0F, 0.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(195, 112)
				.addBox(-8.0F, 0.0F, -1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(388, 87).addBox(-8.0F, -2.0F, -1.0F, 22.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition bone2 = right_shoulder_lower_stairs.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(216, 112).addBox(3.0F, 0.0F, 1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(237, 112)
				.addBox(-8.0F, 0.0F, 1.0F, 8.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(441, 87).addBox(-8.0F, -2.0F, -1.0F, 22.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -22.0F));
		PartDefinition pelvis = golem.addOrReplaceChild("pelvis", CubeListBuilder.create().texOffs(15, 87).addBox(-9.0F, -4.25F, -7.5F, 18.0F, 8.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -23.25F, 0.0F));
		PartDefinition left_leg2 = golem.addOrReplaceChild("left_leg2", CubeListBuilder.create().texOffs(139, 0).addBox(-13.5F, 1.5F, -7.5F, 15.0F, 21.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offset(-7.5F, -22.5F, 0.0F));
		PartDefinition right_leg = golem.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(200, 0).addBox(-1.5F, 1.5F, -7.5F, 15.0F, 21.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offset(7.5F, -22.5F, 0.0F));
		return LayerDefinition.create(meshdefinition, 512, 512);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		golem.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}