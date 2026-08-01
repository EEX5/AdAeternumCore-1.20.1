package com.EEX5.adaeternumcore.datagen.models;

import com.EEX5.adaeternumcore.Adaeternumcore;
import com.EEX5.adaeternumcore.item.AAItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class AAItemModelProvider extends ItemModelProvider {
    public AAItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Adaeternumcore.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
    simpleItem(AAItems.STEEL_SWORD_BLADE_MOLD);
    simpleItem(AAItems.STEEL_PICKAXE_HEAD_MOLD);
    simpleItem(AAItems.STEEL_AXE_HEAD_MOLD);
    simpleItem(AAItems.STEEL_SHOVEL_HEAD_MOLD);
    simpleItem(AAItems.STEEL_HOE_HEAD_MOLD);
    }
    private void simpleItem(RegistryObject<Item> item) {
        withExistingParent(item.getId().getPath(),
                ResourceLocation.withDefaultNamespace("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(Adaeternumcore.MODID, "item/" + item.getId().getPath()));
    }
}
