package net.hydra.tutorialmod.item;

import net.hydra.tutorialmod.TutorialMod;
import net.hydra.tutorialmod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TutorialMod.MOD_ID);

    public static final Supplier<CreativeModeTab> SULFIDE_ITEMS_TAB = CREATIVE_MODE_TAB.register("sulfide_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.SULFIDE.get()))
            .title(Component.translatable("creativetab.tutorialmod.sulfide_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.SULFIDE);
                        output.accept(ModItems.MOLTIDE);
                        output.accept(ModItems.RAW_SULFIDE);
                        output.accept(ModItems.RAW_MOLTIDE);
                        output.accept(ModItems.CHISEL);
                        output.accept(ModItems.IRON_ROD);
                        output.accept(ModItems.CHERRY);
                        output.accept(ModItems.CHERRY_JUICE);
                        output.accept(ModItems.CHARGED_COAL);
                    }).build());

    public static final Supplier<CreativeModeTab> SULFIDE_BLOCKS_TAB = CREATIVE_MODE_TAB.register("sulfide_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.SULFIDE_BLOCK.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, "sulfide_items_tab"))
                    .title(Component.translatable("creativetab.tutorialmod.sulfide_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.SULFIDE_BLOCK);
                        output.accept(ModBlocks.MOLTIDE_BLOCK);
                        output.accept(ModBlocks.RAW_SULFIDE_BLOCK);
                        output.accept(ModBlocks.SULFIDE_ORE);
                        output.accept(ModBlocks.MOLTIDE_ORE);
                        output.accept(ModBlocks.RAW_MOLTIDE_BLOCK);
                        output.accept(ModBlocks.MAGIC_BLOCK);
                        output.accept(ModBlocks.CHARGED_COAL_BLOCK);
                    }).build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
