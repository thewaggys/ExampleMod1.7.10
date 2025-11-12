package net.blossom.ivdrip.Items;

import net.blossom.ivdrip.IvDrip;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.FoodStats;
import net.minecraft.world.World;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.registry.GameRegistry;

public class HealItem extends Item {

    private static final Logger log = LogManager.getLogger(HealItem.class);
    private final String name;
    private final float healQuantity;
    private final int healEveryXTicks;
    private final float foodQuantity;
    private final boolean doesExhaust;

    public HealItem(String name, String textureName, float healQuantity, float foodQuantity, int healEveryXTicks,
        boolean doesExhaust) {

        setUnlocalizedName(name);
        setTextureName(IvDrip.MODID + ":" + textureName);

        this.name = name;
        this.healQuantity = healQuantity;
        this.foodQuantity = foodQuantity;
        this.healEveryXTicks = healEveryXTicks;
        this.doesExhaust = doesExhaust;
    }
    public void register() {
        GameRegistry.registerItem(this, name);
    }


    @Override
    public void onUpdate(ItemStack stack, World worldIn, Entity entityIn, int slot, boolean isSelected) {
        super.onUpdate(stack, worldIn, entityIn, slot, isSelected);
        if (entityIn instanceof EntityPlayer entityPlayer && isSelected && !worldIn.isRemote) {
            if (worldIn.getTotalWorldTime() % (healEveryXTicks) == 0) {
                log.log(Level.WARN, "healed for: " + healQuantity);
                entityPlayer.setHealth(entityPlayer.getHealth() + healQuantity);
                FoodStats fs = entityPlayer.getFoodStats();

                if (!doesExhaust) {
                    fs.addStats(Math.round(foodQuantity), foodQuantity);
                } else {
                    fs.addExhaustion(foodQuantity * 4);
                    log.log(Level.WARN, "omg im so exhaustedddd" + foodQuantity);
                }
            }
        }
    }
}
