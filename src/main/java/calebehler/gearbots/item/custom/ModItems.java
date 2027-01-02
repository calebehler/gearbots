package calebehler.gearbots.item.custom;

import calebehler.gearbots.CreateGearbots;
import calebehler.gearbots.entity.ModEntities;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CreateGearbots.MODID);

    public static final DeferredItem<Item> GEARBOT_TEST_ITEM = ITEMS.registerItem("gearbot_test_item", Item::new);

    public static final DeferredItem<Item> GEARBOT_SPAWN_EGG = ITEMS.register("gearbot_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.GEARBOT, 0xcc9104, 0x1a1a1b,
                    new Item.Properties()));

    public static final DeferredItem<Item> GEARBOT_THROWER_SPAWN_EGG = ITEMS.register("gearbot_thrower_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.GEARBOT_THROWER, 0xcc3104, 0x1a1a1b,
                    new Item.Properties()));

    public static final DeferredItem<Item> SPIKED_COGWHEEL = ITEMS.register("spiked_cogwheel",
            () -> new SpikedCogwheelItem(new Item.Properties()));

    public static final DeferredItem<Item> GOBLIN_MECHANIC_SPAWN_EGG = ITEMS.register("goblin_mechanic_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.GOBLIN_MECHANIC, 0x34712e, 0x41250e,
                    new Item.Properties()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
