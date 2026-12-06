package calebehler.gearbots.item.custom;

import calebehler.gearbots.CreateGearbots;
import calebehler.gearbots.entity.ModEntities;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

import static calebehler.gearbots.entity.ModEntities.GEARBOT;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CreateGearbots.MODID);

    public static final DeferredItem<SpawnEggItem> GEARBOT_SPAWN_EGG = ITEMS.register("gearbot_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.GEARBOT, 0xcc9104, 0x1a1a1b,
                    new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
