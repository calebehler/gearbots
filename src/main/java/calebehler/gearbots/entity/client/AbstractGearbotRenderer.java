package calebehler.gearbots.entity.client;

import calebehler.gearbots.CreateGearbots;
import calebehler.gearbots.entity.custom.AbstractGearbotEntity;
import calebehler.gearbots.entity.custom.GearbotEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class AbstractGearbotRenderer extends MobRenderer<AbstractGearbotEntity, AbstractGearbotModel<AbstractGearbotEntity>> {

    public AbstractGearbotRenderer(EntityRendererProvider.Context context) {
        super(context, new AbstractGearbotModel<>(context.bakeLayer(AbstractGearbotModel.LAYER_LOCATION)), 1f);
    }

    @Override
    public ResourceLocation getTextureLocation(AbstractGearbotEntity gearbotEntity) {
        return ResourceLocation.fromNamespaceAndPath(CreateGearbots.MODID, "textures/entity/gearbot/gearbot_standard_texture.png");
    }

    @Override
    public void render(AbstractGearbotEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        if(entity.isBaby()) {
            poseStack.scale(0.45f, 0.45f, 0.45f);
        }
        else {
            poseStack.scale(1f, 1f, 1f);
        }

        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }
}
