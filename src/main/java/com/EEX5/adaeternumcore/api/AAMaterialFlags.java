package com.EEX5.adaeternumcore.api;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlag;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialIconType;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;

import static com.gregtechceu.gtceu.api.data.tag.TagPrefix.Conditions.hasIngotProperty;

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

    public static final TagPrefix swordblade = new TagPrefix("sword_blade")
            .idPattern("%s_sword_blade")
            .defaultTagPath("sword_blades/%s")
            .unformattedTagPath("sword_blades")
            .langValue("%s Sword Blade")
            .materialAmount(GTValues.M*2)
            .maxStackSize(1)
            .materialIconType(new MaterialIconType("swordblade"))
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasIngotProperty.and(mat -> mat.hasFlag(GENERATE_SWORD_BLADE)));

    public static final TagPrefix pickaxehead = new TagPrefix("pickaxe_head")
            .idPattern("%s_pickaxe_head")
            .defaultTagPath("pickaxe_heads/%s")
            .unformattedTagPath("pickaxe_heads")
            .langValue("%s Pickaxe Head")
            .materialAmount(GTValues.M*3)
            .maxStackSize(1)
            .materialIconType(new MaterialIconType("pickaxehead"))
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasIngotProperty.and(mat -> mat.hasFlag(GENERATE_PICKAXE_HEAD)));

    public static final TagPrefix axehead = new TagPrefix("axe_head")
            .idPattern("%s_axe_head")
            .defaultTagPath("axe_heads/%s")
            .unformattedTagPath("axe_heads")
            .langValue("%s Axe Head")
            .materialAmount(GTValues.M*3)
            .maxStackSize(1)
            .materialIconType(new MaterialIconType("axehead"))
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasIngotProperty.and(mat -> mat.hasFlag(GENERATE_AXE_HEAD)));

    public static final TagPrefix shovelhead = new TagPrefix("shovel_head")
            .idPattern("%s_shovel_head")
            .defaultTagPath("shovel_heads/%s")
            .unformattedTagPath("shovel_heads")
            .langValue("%s Shovel Head")
            .materialAmount(GTValues.M)
            .maxStackSize(1)
            .materialIconType(new MaterialIconType("shovelhead"))
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasIngotProperty.and(mat -> mat.hasFlag(GENERATE_SHOVEL_HEAD)));

    public static final TagPrefix hoehead = new TagPrefix("hoe_head")
            .idPattern("%s_shovel_head")
            .defaultTagPath("shovel_heads/%s")
            .unformattedTagPath("shovel_heads")
            .langValue("%s Shovel Head")
            .materialAmount(GTValues.M)
            .maxStackSize(1)
            .materialIconType(new MaterialIconType("hoehead"))
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasIngotProperty.and(mat -> mat.hasFlag(GENERATE_HOE_HEAD)));

    public static void init() {}
}
