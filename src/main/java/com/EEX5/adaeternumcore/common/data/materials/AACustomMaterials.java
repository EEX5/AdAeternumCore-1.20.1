package com.EEX5.adaeternumcore.common.data.materials;

import com.EEX5.adaeternumcore.Adaeternumcore;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialIconSet;

import static com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlags.*;

public class AACustomMaterials {

    public static Material NITINOL;

    public static void register() {
        NITINOL = new Material.Builder(Adaeternumcore.id("nitinol"))
                .ingot()
                .color(0x1C1C1C)
                .iconSet(MaterialIconSet.METALLIC)
                .flags(GENERATE_PLATE, GENERATE_BOLT_SCREW, GENERATE_ROD, GENERATE_GEAR)
                .buildAndRegister();
    }
}
