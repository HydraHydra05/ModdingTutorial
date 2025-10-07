package net.hydra.tutorialmod.item.custom;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;

public class CherryJuiceItem extends Item{
    public CherryJuiceItem(Properties properties)
    {
        super(properties);
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
         return UseAnim.DRINK;
    }
}
