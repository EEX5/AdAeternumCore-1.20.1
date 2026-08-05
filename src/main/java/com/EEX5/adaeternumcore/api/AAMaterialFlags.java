package com.EEX5.adaeternumcore.api;

import com.EEX5.adaeternumcore.common.data.materials.AAMaterialSets;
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
    public static final MaterialFlag GENERATE_HAMMER_HEAD = new MaterialFlag.Builder("generate_hammer_head")
            .requireProps(PropertyKey.DUST)
            .build();
    public static final MaterialFlag GENERATE_FILE_TIP = new MaterialFlag.Builder("generate_file_tip")
            .requireProps(PropertyKey.DUST)
            .build();
    public static final MaterialFlag GENERATE_SAW_BLADE = new MaterialFlag.Builder("generate_saw_blade")
            .requireProps(PropertyKey.DUST)
            .build();
    public static final MaterialFlag GENERATE_WRENCH_BODY = new MaterialFlag.Builder("generate_wrench_body")
            .requireProps(PropertyKey.DUST)
            .build();
    public static final MaterialFlag GENERATE_PESTLE = new MaterialFlag.Builder("generate_pestle")
            .requireProps(PropertyKey.DUST)
            .build();
    public static final MaterialFlag GENERATE_KNIFE_BLADE = new MaterialFlag.Builder("generate_knife_blade")
            .requireProps(PropertyKey.DUST)
            .build();
    public static final MaterialFlag GENERATE_BUTCHERY_KNIFE_BLADE = new MaterialFlag.Builder("generate_butchery_knife_blade")
            .requireProps(PropertyKey.DUST)
            .build();
    public static final MaterialFlag GENERATE_CROWBAR_BODY = new MaterialFlag.Builder("generate_crowbar_body")
            .requireProps(PropertyKey.DUST)
            .build();
    public static final MaterialFlag GENERATE_MINING_HAMMER_HEAD = new MaterialFlag.Builder("generate_mining_hammer_head")
            .requireProps(PropertyKey.DUST)
            .build();
    public static final MaterialFlag GENERATE_SPADE_HEAD = new MaterialFlag.Builder("generate_spade_head")
            .requireProps(PropertyKey.DUST)
            .build();
    public static final MaterialFlag GENERATE_SCYTHE_BLADE = new MaterialFlag.Builder("generate_scythe_blade")
            .requireProps(PropertyKey.DUST)
            .build();


    public static final TagPrefix sword_blade = new TagPrefix("sword_blade")
            .idPattern("%s_sword_blade")
            .defaultTagPath("sword_blades/%s")
            .unformattedTagPath("sword_blades")
            .langValue("%s Sword Blade")
            .materialAmount(GTValues.M*2)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.SWORD_BLADE)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_SWORD_BLADE));

    public static final TagPrefix pickaxe_head = new TagPrefix("pickaxe_head")
            .idPattern("%s_pickaxe_head")
            .defaultTagPath("pickaxe_heads/%s")
            .unformattedTagPath("pickaxe_heads")
            .langValue("%s Pickaxe Head")
            .materialAmount(GTValues.M*3)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.PICKAXE_HEAD)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_PICKAXE_HEAD));

    public static final TagPrefix axe_head = new TagPrefix("axe_head")
            .idPattern("%s_axe_head")
            .defaultTagPath("axe_heads/%s")
            .unformattedTagPath("axe_heads")
            .langValue("%s Axe Head")
            .materialAmount(GTValues.M*3)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.AXE_HEAD)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_AXE_HEAD));

    public static final TagPrefix shovel_head = new TagPrefix("shovel_head")
            .idPattern("%s_shovel_head")
            .defaultTagPath("shovel_heads/%s")
            .unformattedTagPath("shovel_heads")
            .langValue("%s Shovel Head")
            .materialAmount(GTValues.M)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.SHOVEL_HEAD)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_SHOVEL_HEAD));

    public static final TagPrefix hoe_head = new TagPrefix("hoe_head")
            .idPattern("%s_hoe_head")
            .defaultTagPath("hoe_heads/%s")
            .unformattedTagPath("hoe_heads")
            .langValue("%s Hoe Head")
            .materialAmount(GTValues.M)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.HOE_HEAD)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_HOE_HEAD));

    public static final TagPrefix hammer_head = new TagPrefix("hammer_head")
            .idPattern("%s_hammer_head")
            .defaultTagPath("hammer_heads/%s")
            .unformattedTagPath("hammer_heads")
            .langValue("%s Hammer Head")
            .materialAmount(GTValues.M)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.HAMMER_HEAD)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_HAMMER_HEAD));

    public static final TagPrefix file_tip = new TagPrefix("file_tip")
            .idPattern("%s_file_tip")
            .defaultTagPath("file_tips/%s")
            .unformattedTagPath("file_tips")
            .langValue("%s File Tip")
            .materialAmount(GTValues.M)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.FILE_HEAD)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_FILE_TIP));

    public static final TagPrefix saw_blade = new TagPrefix("saw_blade")
            .idPattern("%s_saw_blade")
            .defaultTagPath("saw_blades/%s")
            .unformattedTagPath("saw_blades")
            .langValue("%s Saw Blade")
            .materialAmount(GTValues.M)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.SAW_BLADE)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_SAW_BLADE));

    public static final TagPrefix wrench_body = new TagPrefix("wrench_body")
            .idPattern("%s_wrench_body")
            .defaultTagPath("wrench_bodies/%s")
            .unformattedTagPath("wrench_bodies")
            .langValue("%s Wrench Body")
            .materialAmount(GTValues.M)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.WRENCH_BODY)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_WRENCH_BODY));

    public static final TagPrefix pestle = new TagPrefix("pestle")
            .idPattern("%s_pestle")
            .defaultTagPath("pestles/%s")
            .unformattedTagPath("pestles")
            .langValue("%s Pestle")
            .materialAmount(GTValues.M)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.PESTLE)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_PESTLE));

    public static final TagPrefix knife_blade = new TagPrefix("knife_blade")
            .idPattern("%s_knife_blade")
            .defaultTagPath("knife_blades/%s")
            .unformattedTagPath("knife_blades")
            .langValue("%s Knife Blade")
            .materialAmount(GTValues.M)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.KNIFE_BLADE)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_KNIFE_BLADE));

    public static final TagPrefix butchery_knife_blade = new TagPrefix("butchery_knife_blade")
            .idPattern("%s_butchery_knife_blade")
            .defaultTagPath("butchery_knife_blades/%s")
            .unformattedTagPath("butchery_knife_blades")
            .langValue("%s Butchery Knife Blade")
            .materialAmount(GTValues.M)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.BUTCHERY_KNIFE_BLADE)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_BUTCHERY_KNIFE_BLADE));

    public static final TagPrefix crowbar_body = new TagPrefix("crowbar_body")
            .idPattern("%s_crowbar_body")
            .defaultTagPath("crowbar_bodies/%s")
            .unformattedTagPath("crowbar_bodies")
            .langValue("%s Crowbar Body")
            .materialAmount(GTValues.M)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.CROWBAR_BODY)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_CROWBAR_BODY));

    public static final TagPrefix mining_hammer_head = new TagPrefix("mining_hammer_head")
            .idPattern("%s_mining_hammer_head")
            .defaultTagPath("mining_hammer_heads/%s")
            .unformattedTagPath("mining_hammer_heads")
            .langValue("%s Mining Hammer Head")
            .materialAmount(GTValues.M)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.MINING_HAMMER_HEAD)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_MINING_HAMMER_HEAD));

    public static final TagPrefix spade_head = new TagPrefix("spade_head")
            .idPattern("%s_spade_head")
            .defaultTagPath("spade_heads/%s")
            .unformattedTagPath("spade_heads")
            .langValue("%s Spade Head")
            .materialAmount(GTValues.M)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.SPADE_HEAD)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_SPADE_HEAD));

    public static final TagPrefix scythe_blade = new TagPrefix("scythe_blade")
            .idPattern("%s_scythe_blade")
            .defaultTagPath("spade_heads/%s")
            .unformattedTagPath("scythe_blade")
            .langValue("%s Scythe Head")
            .materialAmount(GTValues.M)
            .maxStackSize(1)
            .materialIconType(AAMaterialSets.SCYTHE_BLADE)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(AAMaterialFlags.GENERATE_SCYTHE_BLADE));


    public static void init() {}
}
