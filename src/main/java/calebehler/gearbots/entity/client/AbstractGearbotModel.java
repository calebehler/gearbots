package calebehler.gearbots.entity.client;

import calebehler.gearbots.CreateGearbots;
import calebehler.gearbots.entity.custom.AbstractGearbotEntity;
import calebehler.gearbots.entity.custom.GearbotEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class AbstractGearbotModel<T extends AbstractGearbotEntity> extends HierarchicalModel<T> {
    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(CreateGearbots.MODID, "gearbot_standard"), "main");

    private final ModelPart root;
    private final ModelPart head;
    private final ModelPart body;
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
    private final ModelPart bracket;
    private final ModelPart bracket2;
    private final ModelPart wheel;

    public AbstractGearbotModel(ModelPart root) {
        this.root = root.getChild("root");
        this.head = this.root.getChild("head");
        this.body = this.root.getChild("body");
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
        this.bracket = this.body.getChild("bracket");
        this.bracket2 = this.body.getChild("bracket2");
        this.wheel = this.root.getChild("wheel");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.1094F, 5.8571F, 0.0152F));

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 30).addBox(-6.0F, -11.0F, -6.0F, 12.0F, 12.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.1094F, -11.8571F, -0.0152F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-8.0043F, -11.5714F, -8.0F, 16.0F, 14.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1144F, 0.7143F, -0.0195F, 0.0F, 1.5708F, 0.0F));

        PartDefinition right_arm = body.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(76, 84).addBox(-1.5F, -1.55F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0493F, -4.5714F, -12.5F, 3.1416F, 0.0F, 1.5708F));

        PartDefinition right_upper_arm = right_arm.addOrReplaceChild("right_upper_arm", CubeListBuilder.create(), PartPose.offset(0.0F, 0.05F, 0.0F));

        PartDefinition right_forearm = right_upper_arm.addOrReplaceChild("right_forearm", CubeListBuilder.create().texOffs(0, 72).addBox(0.0F, -2.0F, -1.0F, 10.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition right_hand = right_forearm.addOrReplaceChild("right_hand", CubeListBuilder.create().texOffs(84, 76).addBox(-1.0F, -1.58F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(40, 54).addBox(3.0F, -1.48F, -1.9F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 58).addBox(3.0F, -1.48F, 0.9F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(9.5F, -0.02F, 0.0F));

        PartDefinition palm_r1 = right_hand.addOrReplaceChild("palm_r1", CubeListBuilder.create().texOffs(24, 86).addBox(-0.5F, -1.5F, -2.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(44, 86).addBox(0.0F, -2.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 0.02F, 0.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition left_arm = body.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 86).addBox(-1.5F, -1.55F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0507F, -4.5714F, 12.5F, 0.0F, 0.0F, 1.5708F));

        PartDefinition left_upper_arm = left_arm.addOrReplaceChild("left_upper_arm", CubeListBuilder.create(), PartPose.offset(0.0F, 0.05F, 0.0F));

        PartDefinition left_forearm = left_upper_arm.addOrReplaceChild("left_forearm", CubeListBuilder.create().texOffs(60, 74).addBox(0.0F, -2.0F, -1.0F, 10.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition left_hand = left_forearm.addOrReplaceChild("left_hand", CubeListBuilder.create().texOffs(12, 86).addBox(-1.0F, -1.58F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(24, 78).addBox(3.0F, -1.48F, -1.9F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 78).addBox(3.0F, -1.48F, 0.9F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(9.5F, -0.02F, 0.0F));

        PartDefinition palm_r2 = left_hand.addOrReplaceChild("palm_r2", CubeListBuilder.create().texOffs(34, 86).addBox(1.0F, -2.0F, -1.5F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.48F, -0.5F, -1.5708F, 0.0F, 0.0F));

        PartDefinition claw_joint_r1 = left_hand.addOrReplaceChild("claw_joint_r1", CubeListBuilder.create().texOffs(62, 90).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, 0.02F, 0.0F, -1.5708F, 0.0F, 0.0F));

        PartDefinition right_cog = body.addOrReplaceChild("right_cog", CubeListBuilder.create().texOffs(88, 16).addBox(-2.0F, -2.0F, -1.25F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0007F, -4.5714F, -9.75F));

        PartDefinition right_spokes = right_cog.addOrReplaceChild("right_spokes", CubeListBuilder.create().texOffs(0, 78).addBox(-5.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.75F));

        PartDefinition cube_r1 = right_spokes.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(24, 82).addBox(-5.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 2.3562F));

        PartDefinition cube_r2 = right_spokes.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 82).addBox(-5.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.5708F));

        PartDefinition cube_r3 = right_spokes.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(60, 80).addBox(-5.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition left_cog = body.addOrReplaceChild("left_cog", CubeListBuilder.create().texOffs(88, 21).addBox(-2.0F, -2.0F, -1.25F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0007F, -4.5714F, 9.75F, 0.0F, 3.1416F, 0.0F));

        PartDefinition left_spokes = left_cog.addOrReplaceChild("left_spokes", CubeListBuilder.create().texOffs(84, 0).addBox(-5.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.75F));

        PartDefinition cube_r4 = left_spokes.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(84, 12).addBox(-4.2929F, -1.7071F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 2.3562F));

        PartDefinition cube_r5 = left_spokes.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(84, 8).addBox(-4.0F, -1.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 1.5708F));

        PartDefinition cube_r6 = left_spokes.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(84, 4).addBox(-4.2929F, -0.2929F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0F, 0.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition bracket = body.addOrReplaceChild("bracket", CubeListBuilder.create().texOffs(48, 30).addBox(-1.8571F, -6.3571F, -7.0F, 4.0F, 3.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(84, 70).addBox(-1.8571F, -3.3571F, 2.0F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(64, 18).addBox(-2.3571F, 3.6429F, -4.0F, 4.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(24, 72).addBox(-1.8571F, -3.3571F, -5.0F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(84, 28).addBox(-1.8571F, -3.3571F, -2.0F, 3.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(66, 90).addBox(-0.3571F, -0.3571F, 2.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(70, 90).addBox(-0.3571F, -0.3571F, -3.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1436F, 8.7857F, 5.9F, 0.0F, -1.5708F, 0.0F));

        PartDefinition bracket2 = body.addOrReplaceChild("bracket2", CubeListBuilder.create().texOffs(48, 47).addBox(-1.8571F, -6.3571F, -7.0F, 4.0F, 3.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(62, 84).addBox(-1.8571F, -3.3571F, 2.0F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(60, 64).addBox(-2.3571F, 3.6429F, -4.0F, 4.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(84, 64).addBox(-1.8571F, -3.3571F, -5.0F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(84, 40).addBox(-1.8571F, -3.3571F, -2.0F, 3.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(74, 90).addBox(-0.3571F, -0.3571F, 2.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(78, 90).addBox(-0.3571F, -0.3571F, -3.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0007F, 8.7857F, -5.8571F, 0.0F, 1.5708F, 0.0F));

        PartDefinition wheel = root.addOrReplaceChild("wheel", CubeListBuilder.create().texOffs(88, 82).addBox(-4.0F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(88, 86).addBox(3.0F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(48, 84).addBox(2.25F, -3.0F, -3.0F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(84, 52).addBox(-3.25F, -3.0F, -3.0F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(0, 54).addBox(-3.0F, -7.0F, -2.0F, 6.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.1094F, 11.1429F, 0.0348F));

        PartDefinition cube_r7 = wheel.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(20, 54).addBox(-3.0F, -7.0F, -2.0F, 6.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r8 = wheel.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(64, 0).addBox(-3.0F, -7.0F, -2.0F, 6.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r9 = wheel.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(40, 64).addBox(-3.0F, -7.0F, -2.0F, 6.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -1.5708F, 0.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public ModelPart root(){
        return root;
    }

    private void applyHeadRotation(float headYaw, float headPitch) {
        headYaw = Mth.clamp(headYaw, -30f, 30f);
        headPitch = Mth.clamp(headPitch, -20f, 40f);

        this.head.yRot = headYaw * ((float)Math.PI / 180f);
        this.head.xRot = headPitch * ((float)Math.PI / 180f);
    }


    @Override
    public void setupAnim(AbstractGearbotEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        //Resets each part to its base position, otherwise subsequent animations would become additive
        this.root().getAllParts().forEach(ModelPart::resetPose);

        this.applyHeadRotation(netHeadYaw, headPitch);

        float wheelRotSpeed = 0.6f;
        this.animateWalk(AbstractGearbotAnimations.ANIM_GEARBOT_WALK, limbSwing, limbSwingAmount, 2f, 2.5f);
        this.wheel.xRot = limbSwing * wheelRotSpeed;

        this.animate(entity.idleAnimationState, AbstractGearbotAnimations.ANIM_GEARBOT_IDLE, ageInTicks, 1f);
        this.animate(entity.attackAnimationState, AbstractGearbotAnimations.ANIM_GEARBOT_MELEE, ageInTicks, 1f);
        this.animate(entity.rangedAttackAnimationState, AbstractGearbotAnimations.ANIM_GEARBOT_RANGED, ageInTicks, 1f);


    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }
}