package net.hydra.tutorialmod.item;

import net.hydra.tutorialmod.TutorialMod;
import net.hydra.tutorialmod.item.custom.CherryJuiceItem;
import net.hydra.tutorialmod.item.custom.ChiselItem;
import net.hydra.tutorialmod.item.custom.FuelItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TutorialMod.MOD_ID);

    public static final DeferredItem<Item> SULFIDE = ITEMS.register("sulfide",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MOLTIDE = ITEMS.register("moltide",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_SULFIDE = ITEMS.register("raw_sulfide",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_MOLTIDE = ITEMS.register("raw_moltide",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CHISEL = ITEMS.register("chisel",
            () -> new ChiselItem(new Item.Properties().durability(120)));
    public static final DeferredItem<Item> IRON_ROD = ITEMS.register("iron_rod",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CHERRY = ITEMS.register("cherry",
            () -> new Item(new Item.Properties().food(ModFoodProperties.CHERRY)));
    public static final DeferredItem<Item> CHERRY_JUICE = ITEMS.register("cherry_juice",
            () -> new CherryJuiceItem(new Item.Properties().food(ModFoodProperties.CHERRY_JUICE)));
    public static final DeferredItem<Item> CHARGED_COAL = ITEMS.register("charged_coal",
            () -> new FuelItem(new Item.Properties(), 50000));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
