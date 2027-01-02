package calebehler.gearbots.entity;

import calebehler.gearbots.CreateGearbots;
import calebehler.gearbots.entity.custom.GearbotStandard;
import calebehler.gearbots.entity.custom.GearbotThrower;
import calebehler.gearbots.entity.custom.GoblinMechanic;
import calebehler.gearbots.entity.custom.SpikedCogwheelEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, CreateGearbots.MODID);

    public static final Supplier<EntityType<GearbotStandard>> GEARBOT =
            ENTITY_TYPES.register("gearbot",
                    () -> EntityType.Builder.of(GearbotStandard::new, MobCategory.MONSTER)
                    .sized(1f, 2.5f).build("gearbot"));

    public static final Supplier<EntityType<GearbotThrower>> GEARBOT_THROWER =
            ENTITY_TYPES.register("gearbot_thrower",
                    () -> EntityType.Builder.of(GearbotThrower::new, MobCategory.MONSTER)
                            .sized(1f, 2.5f).build("gearbot_thrower"));

    //NOTE that we need to specify the Entity type in the Builder.of() method here
    public static final Supplier<EntityType<SpikedCogwheelEntity>> SPIKED_COGWHEEL =
            ENTITY_TYPES.register("spiked_cogwheel",
                    () -> EntityType.Builder.<SpikedCogwheelEntity>of(SpikedCogwheelEntity::new, MobCategory.MISC)
                    .sized(1f, 1f).build("spiked_cogwheel"));


    public static final Supplier<EntityType<GoblinMechanic>> GOBLIN_MECHANIC =
            ENTITY_TYPES.register("goblin_mechanic",
                    () -> EntityType.Builder.of(GoblinMechanic::new, MobCategory.CREATURE)
                            .sized(1f, 0.5f).build("goblin_mechanic"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }



}
