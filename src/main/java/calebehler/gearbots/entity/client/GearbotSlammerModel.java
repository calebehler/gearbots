package calebehler.gearbots.entity.client;// Made with Blockbench 5.1.4
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import calebehler.gearbots.CreateGearbots;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class GearbotSlammerModel<T extends Entity> extends HierarchicalModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(CreateGearbots.MODID, "gearbot_slammer"), "main");
	private final ModelPart body;
	private final ModelPart shaft;
	private final ModelPart right_arm;
	private final ModelPart right_upper_arm;
	private final ModelPart right_forearm;
	private final ModelPart right_hand;
	private final ModelPart left_arm;
	private final ModelPart left_upper_arm;
	private final ModelPart left_forearm;
	private final ModelPart left_hand;
	private final ModelPart right_cog;
	private final ModelPart right_spokes;
	private final ModelPart left_cog;
	private final ModelPart left_spokes;
	private final ModelPart press;

	public GearbotSlammerModel(ModelPart root) {
		this.body = root.getChild("body");
		this.shaft = this.body.getChild("shaft");
		this.right_arm = this.body.getChild("right_arm");
		this.right_upper_arm = this.right_arm.getChild("right_upper_arm");
		this.right_forearm = this.right_upper_arm.getChild("right_forearm");
		this.right_hand = this.right_forearm.getChild("right_hand");
		this.left_arm = this.body.getChild("left_arm");
		this.left_upper_arm = this.left_arm.getChild("left_upper_arm");
		this.left_forearm = this.left_upper_arm.getChild("left_forearm");
		this.left_hand = this.left_forearm.getChild("left_hand");
		this.right_cog = this.body.getChild("right_cog");
		this.right_spokes = this.right_cog.getChild("right_spokes");
		this.left_cog = this.body.getChild("left_cog");
		this.left_spokes = this.left_cog.getChild("left_spokes");
		this.press = root.getChild("press");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 42).addBox(-5.995F, -17.9F, -5.3F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(64, 0).addBox(6.005F, -3.9F, -7.3F, 2.0F, 12.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-7.995F, -5.9F, -7.3F, 16.0F, 2.0F, 16.0F, new CubeDeformation(0.0F))
		.texOffs(0, 18).addBox(-5.995F, -3.9F, -6.3F, 12.0F, 10.0F, 14.0F, new CubeDeformation(0.0F))
		.texOffs(48, 42).addBox(-7.995F, -3.9F, -7.3F, 2.0F, 12.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.705F, 2.9F, 0.0F, 0.0F, 1.5708F, 0.0F));

		PartDefinition shaft = body.addOrReplaceChild("shaft", CubeListBuilder.create().texOffs(0, 66).addBox(-2.0F, -2.0F, -8.0F, 4.0F, 4.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.005F, 2.1F, 0.7F));

		PartDefinition right_arm = body.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(52, 18).addBox(-1.5F, -1.55F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.045F, 2.1F, -11.8F, 3.1416F, 0.0F, 1.5708F));

		PartDefinition right_upper_arm = right_arm.addOrReplaceChild("right_upper_arm", CubeListBuilder.create(), PartPose.offset(0.0F, 0.05F, 0.0F));

		PartDefinition right_forearm = right_upper_arm.addOrReplaceChild("right_forearm", CubeListBuilder.create().texOffs(72, 70).addBox(-1.0F, -2.0F, -3.0F, 10.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 0.0F, 2.0F));

		PartDefinition right_hand = right_forearm.addOrReplaceChild("right_hand", CubeListBuilder.create().texOffs(14, 91).addBox(-5.0F, -2.1F, -3.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(52, 24).addBox(-1.0F, -2.0F, -3.8F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(40, 66).addBox(-1.0F, -2.0F, -1.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(12.5F, 0.5F, -0.1F));

		PartDefinition palm_r1 = right_hand.addOrReplaceChild("palm_r1", CubeListBuilder.create().texOffs(50, 91).addBox(0.0F, -2.0F, -1.5F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.0F, -2.4F, -1.5708F, 0.0F, 0.0F));

		PartDefinition claw_joint_r1 = right_hand.addOrReplaceChild("claw_joint_r1", CubeListBuilder.create().texOffs(70, 96).addBox(0.0F, -2.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -0.5F, -1.9F, -1.5708F, 0.0F, 0.0F));

		PartDefinition left_arm = body.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(26, 91).addBox(-1.5F, -1.55F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.055F, 2.1F, 13.2F, 0.0F, 0.0F, 1.5708F));

		PartDefinition left_upper_arm = left_arm.addOrReplaceChild("left_upper_arm", CubeListBuilder.create(), PartPose.offset(0.0F, 0.05F, 0.0F));

		PartDefinition left_forearm = left_upper_arm.addOrReplaceChild("left_forearm", CubeListBuilder.create().texOffs(72, 76).addBox(-1.0F, -2.0F, -3.0F, 10.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 0.0F, 2.0F));

		PartDefinition left_hand = left_forearm.addOrReplaceChild("left_hand", CubeListBuilder.create().texOffs(38, 91).addBox(-5.0F, -2.1F, -3.4F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(92, 38).addBox(-1.0F, -2.0F, -3.8F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(96, 68).addBox(-1.0F, -2.0F, -1.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(12.5F, 0.5F, -0.1F));

		PartDefinition palm_r2 = left_hand.addOrReplaceChild("palm_r2", CubeListBuilder.create().texOffs(60, 91).addBox(0.0F, -2.0F, -1.5F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.0F, -2.4F, -1.5708F, 0.0F, 0.0F));

		PartDefinition claw_joint_r2 = left_hand.addOrReplaceChild("claw_joint_r2", CubeListBuilder.create().texOffs(96, 72).addBox(0.0F, -2.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -0.5F, -1.9F, -1.5708F, 0.0F, 0.0F));

		PartDefinition right_cog = body.addOrReplaceChild("right_cog", CubeListBuilder.create().texOffs(92, 28).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.005F, 2.1F, -8.3F));

		PartDefinition right_spokes = right_cog.addOrReplaceChild("right_spokes", CubeListBuilder.create().texOffs(84, 56).addBox(-5.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = right_spokes.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 86).addBox(-5.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.3562F));

		PartDefinition cube_r2 = right_spokes.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(84, 64).addBox(-5.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));

		PartDefinition cube_r3 = right_spokes.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(84, 60).addBox(-5.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition left_cog = body.addOrReplaceChild("left_cog", CubeListBuilder.create().texOffs(92, 33).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.005F, 2.1F, 9.7F, 0.0F, 3.1416F, 0.0F));

		PartDefinition left_spokes = left_cog.addOrReplaceChild("left_spokes", CubeListBuilder.create().texOffs(86, 82).addBox(-5.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r4 = left_spokes.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(48, 87).addBox(-5.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.3562F));

		PartDefinition cube_r5 = left_spokes.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(24, 87).addBox(-5.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));

		PartDefinition cube_r6 = left_spokes.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(86, 86).addBox(-5.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

		PartDefinition press = partdefinition.addOrReplaceChild("press", CubeListBuilder.create().texOffs(56, 70).addBox(-2.0F, -1.0714F, -2.0F, 4.0F, 10.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(40, 70).addBox(-2.0F, -14.0714F, -2.0F, 4.0F, 13.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 90).addBox(-3.0F, -1.0714F, -3.0F, 6.0F, 10.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(86, 90).addBox(-3.0F, -1.0714F, 2.0F, 6.0F, 10.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(72, 82).addBox(-3.0F, -14.0714F, 2.0F, 6.0F, 13.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(84, 42).addBox(-3.0F, -14.0714F, -3.0F, 6.0F, 13.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(52, 28).addBox(-5.0F, 8.9286F, -5.0F, 10.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 11.0714F, 0.0F, 0.0F, 1.5708F, 0.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
		body.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
		press.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
	}

	@Override
	public ModelPart root() {
		return body;
	}
}