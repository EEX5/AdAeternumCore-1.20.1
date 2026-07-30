package com.EEX5.adaeternumcore;

import com.EEX5.adaeternumcore.api.AAMaterialFlags;
import com.EEX5.adaeternumcore.api.AATagPrefix;
import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.api.data.chemical.material.event.MaterialEvent;
import com.gregtechceu.gtceu.api.data.chemical.material.event.MaterialRegistryEvent;
import com.gregtechceu.gtceu.api.data.chemical.material.registry.MaterialRegistry;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class AARegistries {
    public static final GTRegistrate REGISTRATE = GTRegistrate.create(Adaeternumcore.MODID);

    @SubscribeEvent
    public static void registerMaterialRegistry(MaterialRegistryEvent event) {
        MaterialRegistry MATERIAL_REGISTRY = GTCEuAPI.materialManager.createRegistry(Adaeternumcore.MODID);
    }

    @SubscribeEvent
    public static void registerMaterials(MaterialEvent event){
        AAMaterialFlags.register();
        AATagPrefix.register();
    }
}