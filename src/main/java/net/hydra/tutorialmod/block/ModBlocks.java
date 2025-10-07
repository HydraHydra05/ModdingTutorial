package net.hydra.tutorialmod.block;

import net.hydra.tutorialmod.TutorialMod;
import net.hydra.tutorialmod.block.custom.MagicBlock;
import net.hydra.tutorialmod.item.ModItems;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(TutorialMod.MOD_ID);

    public static final DeferredBlock<Block> SULFIDE_BLOCK = registerBlock("sulfide_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));
    public static final DeferredBlock<Block> MOLTIDE_BLOCK = registerBlock("moltide_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST_CLUSTER).
                    lightLevel(state -> 20)));
    public static final DeferredBlock<Block> RAW_SULFIDE_BLOCK = registerBlock("raw_sulfide_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.CORAL_BLOCK)));
    public static final DeferredBlock<Block> RAW_MOLTIDE_BLOCK = registerBlock("raw_moltide_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.NETHER_BRICKS)
                    .lightLevel(state -> 10)));
    public static final DeferredBlock<Block> SULFIDE_ORE = registerBlock("sulfide_ore",
            () -> new DropExperienceBlock(UniformInt.of(6, 8),
                    BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops().sound(SoundType.DRIPSTONE_BLOCK)));
    public static final DeferredBlock<Block> MOLTIDE_ORE = registerBlock("moltide_ore",
            () -> new DropExperienceBlock(UniformInt.of(8, 10),
                    BlockBehaviour.Properties.of().strength(4f).requiresCorrectToolForDrops().
                            sound(SoundType.NETHER_GOLD_ORE).lightLevel(state -> 8)));
    public static final DeferredBlock<Block> MAGIC_BLOCK = registerBlock("magic_block",
            () -> new MagicBlock(BlockBehaviour.Properties.of()
                    .strength(3f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));
    public static final DeferredBlock<Block> CHARGED_COAL_BLOCK = registerBlock("charged_coal_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.CORAL_BLOCK)
                    .lightLevel(state -> 9)));


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }


    public static void register(IEventBus eventBus)
    {
        BLOCKS.register(eventBus);
    }
}
