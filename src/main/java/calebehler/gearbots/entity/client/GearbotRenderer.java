package calebehler.gearbots.entity.client;

import calebehler.gearbots.CreateGearbots;
import calebehler.gearbots.entity.custom.GearbotStandard;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GearbotRenderer extends MobRenderer<GearbotStandard, GearbotModel<GearbotStandard>> {

    public GearbotRenderer(EntityRendererProvider.Context context) {
        super(context, new GearbotModel<>(context.bakeLayer(GearbotModel.LAYER_LOCATION)), 1f);
    }

    @Override
    public ResourceLocation getTextureLocation(GearbotStandard gearbotStandard) {
        return ResourceLocation.fromNamespaceAndPath(CreateGearbots.MODID, "textures/entity/gearbot/gearbot_standard_texture.png");
    }

    @Override
    public void render(GearbotStandard entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        if(entity.isBaby()) {
            poseStack.scale(0.45f, 0.45f, 0.45f);
        }
        else {
            poseStack.scale(1f, 1f, 1f);
        }

        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }
}
