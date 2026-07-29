package com.EEX5.adaeternumcore.item;

import com.EEX5.adaeternumcore.Adaeternumcore;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class AAItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Adaeternumcore.MODID);
    //Molds
    /*
    List of potential mold tiers:
    - Clay, 1 use
    - Steel
     */
    public static final RegistryObject<Item> STEEL_SWORD_BLADE_MOLD = ITEMS.register("steel_sword_blade_mold",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STEEL_PICKAXE_HEAD_MOLD = ITEMS.register("steel_pickaxe_head_mold",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STEEL_AXE_HEAD_MOLD = ITEMS.register("steel_axe_head_mold",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STEEL_SHOVEL_HEAD_MOLD = ITEMS.register("steel_shovel_head_mold",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STEEL_HOE_HEAD_MOLD = ITEMS.register("steel_hoe_head_mold",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
