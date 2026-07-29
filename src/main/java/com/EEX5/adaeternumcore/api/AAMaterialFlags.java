package com.EEX5.adaeternumcore.api;

import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlag;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;

public class AAMaterialFlags {

    public static final MaterialFlag GENERATE_SWORD_BLADE = new MaterialFlag.Builder("generate_sword_blade")
            .requireProps(PropertyKey.DUST)
            .build();
    public static final MaterialFlag GENERATE_PICKAXE_HEAD = new MaterialFlag.Builder("generate_pickaxe_head")
            .requireProps(PropertyKey.DUST)
            .build();
    public static final MaterialFlag GENERATE_AXE_HEAD = new MaterialFlag.Builder("generate_axe_head")
            .requireProps(PropertyKey.DUST)
            .build();
    public static final MaterialFlag GENERATE_SHOVEL_HEAD = new MaterialFlag.Builder("generate_shovel_head")
            .requireProps(PropertyKey.DUST)
            .build();
    public static final MaterialFlag GENERATE_HOE_HEAD = new MaterialFlag.Builder("generate_hoe_head")
            .requireProps(PropertyKey.DUST)
            .build();

    public static void register() {
        new AAMaterialFlags();
    }
}
