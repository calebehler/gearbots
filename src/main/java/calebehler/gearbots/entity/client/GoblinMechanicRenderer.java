package calebehler.gearbots.entity.client;

import calebehler.gearbots.CreateGearbots;
import calebehler.gearbots.entity.custom.GoblinMechanic;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GoblinMechanicRenderer extends MobRenderer<GoblinMechanic, GoblinMechanicModel<GoblinMechanic>> {

    public GoblinMechanicRenderer(EntityRendererProvider.Context context) {
        super(context, new GoblinMechanicModel<>(context.bakeLayer(GoblinMechanicModel.LAYER_LOCATION)), 0.25f);
    }

    @Override
    public ResourceLocation getTextureLocation(GoblinMechanic goblinMechanic) {
        return ResourceLocation.fromNamespaceAndPath(CreateGearbots.MODID, "textures/entity/goblin_mechanic/goblin_mechanic.png");
    }

    @Override
    public void render(GoblinMechanic entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        if(entity.isBaby()) {
            poseStack.scale(0.45f, 0.45f, 0.45f);
        }
        else {
            poseStack.scale(1f, 1f, 1f);
        }

        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }
}