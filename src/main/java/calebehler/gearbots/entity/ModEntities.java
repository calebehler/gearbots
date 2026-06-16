package calebehler.gearbots.entity;

import calebehler.gearbots.CreateGearbots;
import calebehler.gearbots.entity.custom.CogwheelProjectile;
import calebehler.gearbots.entity.custom.GearbotEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import javax.swing.text.html.parser.Entity;
import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, CreateGearbots.MODID);

    public static final Supplier<EntityType<GearbotEntity>> GEARBOT =
            ENTITY_TYPES.register("gearbot",
                    () -> EntityType.Builder.of(GearbotEntity::new, MobCategory.MONSTER)
                    .sized(1f, 1f).build("gearbot"));


    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }



}
