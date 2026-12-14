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
public class Modelobsidianbeacon<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("goety_unique", "modelobsidianbeacon"), "main");
	public final ModelPart body;
	public final ModelPart core;
	public final ModelPart top;
	public final ModelPart bone4;
	public final ModelPart bone2;
	public final ModelPart bone3;
	public final ModelPart bone;
	public final ModelPart bb_main;

	public Modelobsidianbeacon(ModelPart root) {
		this.body = root.getChild("body");
		this.core = root.getChild("core");
		this.top = root.getChild("top");
		this.bone4 = this.top.getChild("bone4");
		this.bone2 = this.top.getChild("bone2");
		this.bone3 = this.top.getChild("bone3");
		this.bone = this.top.getChild("bone");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition body = partdefinition.addOrReplaceChild("body",
				CubeListBuilder.create().texOffs(0, 28).addBox(-16.0F, -24.0F, 1.0F, 8.0F, 24.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(48, 28).addBox(8.0F, -24.0F, 1.0F, 8.0F, 24.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(96, 18)
						.addBox(8.0F, -24.0F, -7.0F, 8.0F, 24.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(96, 82).addBox(-16.0F, -24.0F, -7.0F, 8.0F, 24.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(0, 100)
						.addBox(-16.0F, -24.0F, 17.0F, 8.0F, 24.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(48, 68).addBox(-8.0F, -24.0F, 17.0F, 16.0F, 24.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(96, 50)
						.addBox(8.0F, -24.0F, 17.0F, 8.0F, 24.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(0, 68).addBox(-8.0F, -24.0F, -7.0F, 16.0F, 24.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, -9.0F));
		PartDefinition core = partdefinition.addOrReplaceChild("core",
				CubeListBuilder.create().texOffs(104, 124).addBox(-3.0F, -12.0F, -3.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)).texOffs(0, 0).addBox(-9.0F, -24.0F, -9.0F, 16.0F, 12.0F, 16.0F, new CubeDeformation(0.0F)),
				PartPose.offset(1.0F, 24.0F, 1.0F));
		PartDefinition top = partdefinition.addOrReplaceChild("top", CubeListBuilder.create(), PartPose.offset(-7.0F, -14.0F, 1.0F));
		PartDefinition bone4 = top.addOrReplaceChild("bone4",
				CubeListBuilder.create().texOffs(88, 114).addBox(-1.0F, -2.0F, -1.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)).texOffs(32, 124).addBox(1.0F, 0.0F, -1.0F, 6.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(128, 16)
						.addBox(-1.0F, 0.0F, -1.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(72, 120).addBox(-1.0F, 0.0F, 1.0F, 2.0F, 14.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, -8.0F));
		PartDefinition bone2 = top.addOrReplaceChild("bone2",
				CubeListBuilder.create().texOffs(120, 114).addBox(-1.0F, 0.0F, 5.0F, 6.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(56, 120).addBox(5.0F, 0.0F, -1.0F, 2.0F, 14.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(48, 124)
						.addBox(5.0F, 0.0F, 5.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(56, 100).addBox(-1.0F, -2.0F, -1.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(8.0F, 0.0F, 0.0F));
		PartDefinition bone3 = top.addOrReplaceChild("bone3",
				CubeListBuilder.create().texOffs(128, 0).addBox(5.0F, 0.0F, -1.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(56, 120).addBox(5.0F, 0.0F, 1.0F, 2.0F, 14.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(88, 124)
						.addBox(-1.0F, 0.0F, -1.0F, 6.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(56, 110).addBox(-1.0F, -2.0F, -1.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(8.0F, 0.0F, -8.0F));
		PartDefinition bone = top.addOrReplaceChild("bone",
				CubeListBuilder.create().texOffs(128, 32).addBox(-1.0F, 0.0F, 5.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(72, 120).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 14.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(32, 124)
						.addBox(1.0F, 0.0F, 5.0F, 6.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)).texOffs(64, 18).addBox(-1.0F, -2.0F, -1.0F, 8.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 0.0F, 0.0F));
		PartDefinition bb_main = partdefinition.addOrReplaceChild("bb_main",
				CubeListBuilder.create().texOffs(64, 0).addBox(-8.0F, -2.0F, -8.0F, 16.0F, 2.0F, 16.0F, new CubeDeformation(0.0F)).texOffs(32, 100).addBox(-3.0F, -20.0F, -3.0F, 6.0F, 18.0F, 6.0F, new CubeDeformation(0.0F)),
				PartPose.offset(0.0F, 24.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		core.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		top.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bb_main.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}