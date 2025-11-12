package net.blossom.ivdrip.Items;

import cpw.mods.fml.common.registry.GameRegistry;
import net.blossom.ivdrip.IvDrip;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.world.World;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BuffItem extends Item {

    private static final Logger log = LogManager.getLogger(BuffItem.class);
    private final String name;

    public BuffItem(Potion potion, int potionStrength, String name, String textureName) {
        setTextureName(IvDrip.MODID + ":" + textureName);
        this.name = name;
    }

    private void applyPotion(Entity target) {
        NBTTagCompound entityData = target.getEntityData();
        log.log(Level.WARN, entityData);
    }
    public void register() {
        GameRegistry.registerItem(this, name);
    }

    @Override
    public ItemStack onItemRightClick(ItemStack itemStackIn, World worldIn, EntityPlayer player) {
        applyPotion(player);
        return super.onItemRightClick(itemStackIn, worldIn, player);
    }
}
