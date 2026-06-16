package calebehler.gearbots.entity.client;

import calebehler.gearbots.CreateGearbots;
import calebehler.gearbots.entity.custom.GearbotEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GearbotSlammerRenderer extends MobRenderer<GearbotSlammerEntity, GearbotModel<GearbotEntity>> {

    public GearbotSlammerRenderer(EntityRendererProvider.Context context) {
        super(context, new GearbotModel<>(context.bakeLayer(GearbotModel.LAYER_LOCATION)), 0.25f);
    }

    @Override
    public ResourceLocation getTextureLocation(GearbotEntity gearbotEntity) {
        return ResourceLocation.fromNamespaceAndPath(CreateGearbots.MODID, "textures/entity/gearbot_slammer/slammer_texture.png");
    }

    @Override
    public void render(GearbotEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        if(entity.isBaby()) {
            poseStack.scale(0.45f, 0.45f, 0.45f);
        }
        else {
            poseStack.scale(1f, 1f, 1f);
        }

        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }
}
