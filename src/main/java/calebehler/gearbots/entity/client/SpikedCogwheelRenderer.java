package calebehler.gearbots.entity.client;

import calebehler.gearbots.CreateGearbots;
import calebehler.gearbots.entity.custom.GearbotEntity;
import calebehler.gearbots.entity.custom.SpikedCogwheelEntity;
import calebehler.gearbots.item.custom.ModItems;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.item.ItemColors;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class SpikedCogwheelRenderer extends EntityRenderer<SpikedCogwheelEntity> {

    public final ItemStack itemStack = new ItemStack(ModItems.SPIKED_COGWHEEL.get());
    private final ItemRenderer itemRenderer;

    public SpikedCogwheelRenderer(EntityRendererProvider.Context context) {
        super(context);
        itemRenderer = context.getItemRenderer();
    }


    @Override
    public void render(SpikedCogwheelEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {

        poseStack.pushPose();

        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTicks, entity.yRotO, entity.getYRot())));
        poseStack.mulPose(Axis.XP.rotationDegrees(Mth.lerp(partialTicks, entity.xRotO, entity.getXRot())));

        float spin = (entity.tickCount + partialTicks) * 20.0F;
        poseStack.mulPose(Axis.YP.rotationDegrees(-spin));

        //poseStack.mulPose(Axis.ZP.rotationDegrees(-45.0F));

        this.itemRenderer.renderStatic(
                entity.getItem(),
                ItemDisplayContext.FIXED,
                packedLight,
                OverlayTexture.NO_OVERLAY,
                poseStack,
                buffer,
                entity.level(),
                entity.getId()
        );
        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(SpikedCogwheelEntity entity){
        return InventoryMenu.BLOCK_ATLAS;
    }

}
