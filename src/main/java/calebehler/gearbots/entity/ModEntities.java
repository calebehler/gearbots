package calebehler.gearbots.entity;

import calebehler.gearbots.CreateGearbots;
import calebehler.gearbots.entity.custom.GearbotEntity;
import calebehler.gearbots.entity.custom.SpikedCogwheelEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, CreateGearbots.MODID);

    public static final Supplier<EntityType<GearbotEntity>> GEARBOT =
            ENTITY_TYPES.register("gearbot",
                    () -> EntityType.Builder.of(GearbotEntity::new, MobCategory.MONSTER)
                    .sized(1f, 2.5f).build("gearbot"));

    //NOTE that we need to specify the Entity type in the Builder.of() method here
    public static final Supplier<EntityType<SpikedCogwheelEntity>> SPIKED_COGWHEEL =
            ENTITY_TYPES.register("spiked_cogwheel",
                    () -> EntityType.Builder.<SpikedCogwheelEntity>of(SpikedCogwheelEntity::new, MobCategory.MISC)
                    .sized(1f, 1f).build("spiked_cogwheel"));


    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }



}
