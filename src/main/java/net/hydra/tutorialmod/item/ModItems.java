package net.hydra.tutorialmod.item;

import net.hydra.tutorialmod.TutorialMod;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TutorialMod.MOD_ID);

    public static final DeferredItem<Item> SULFIDE = ITEMS.register("sulfide",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_SULFIDE = ITEMS.register("raw_sulfide",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
