package calebehler.gearbots.event;

import calebehler.gearbots.CreateGearbots;
import calebehler.gearbots.datagen.ModItemModelProvider;
import calebehler.gearbots.entity.ModEntities;
import calebehler.gearbots.entity.client.GearbotModel;
import calebehler.gearbots.entity.custom.GearbotEntity;
import calebehler.gearbots.entity.custom.SpikedCogwheelEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = CreateGearbots.MODID)
public class ModEventBusEvents {

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event){
        event.registerLayerDefinition(GearbotModel.LAYER_LOCATION, GearbotModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event){
        event.put(ModEntities.GEARBOT.get(), GearbotEntity.createAttributes().build());
    }


}
