package net.blossom.ivdrip.Items;

import net.minecraft.potion.Potion;

public class ItemList {

    public static final HealItem IVDRIP = new HealItem("ivDrip", "ivDrip", 0f, 0.5f, 40, false);
    public static final HealItem CELLULARNANOBOTS = new HealItem(
        "cellularNanobots",
        "cellularNanobots",
        2f,
        0.5f,
        40,
        true);
    public static final BuffItem CORTISOLINHIBITER = new BuffItem(Potion.moveSpeed, 1, "cortisolInhibiter", "cortisolInhibiter");

    public static void registerItems() {
        IVDRIP.register();
        CELLULARNANOBOTS.register();
        CORTISOLINHIBITER.register();
    }

}
