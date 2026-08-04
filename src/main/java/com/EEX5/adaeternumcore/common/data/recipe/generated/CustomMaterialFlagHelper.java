package com.EEX5.adaeternumcore.common.data.recipe.generated;
import com.EEX5.adaeternumcore.api.AAMaterialFlags;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;

public class CustomMaterialFlagHelper {

    //Sword Blades
    public static void addSwordBlade(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_SWORD_BLADE);
    }

    public static void addSwordBlades(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addSwordBlade(m);
        }
    }

    //Pickaxe Heads
    public static void addPickaxeHead(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_PICKAXE_HEAD);
    }

    public static void addPickaxeHeads(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addPickaxeHead(m);
        }
    }

    //Axe Heads
    public static void addAxeHead(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_AXE_HEAD);
    }

    public static void addAxeHeads(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addAxeHead(m);
        }
    }

    //Shovel Heads
    public static void addShovelHead(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_SHOVEL_HEAD);
    }

    public static void addShovelHeads(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addShovelHead(m);
        }
    }

    //Hoe Heads
    public static void addHoeHead(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_HOE_HEAD);
    }

    public static void addHoeHeads(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addHoeHead(m);
        }
    }

    //Hammer Heads
    public static void addHammerHead(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_HAMMER_HEAD);
    }

    public static void addHammerHeads(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addHammerHead(m);
        }
    }

    //File Tips
    public static void addFileTip(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_FILE_TIP);
    }

    public static void addFileTips(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addFileTip(m);
        }
    }

    //Saw blades
    public static void addSawBlade(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_SAW_BLADE);
    }

    public static void addSawBlades(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addSawBlade(m);
        }
    }

    //Wrench Bodies
    public static void addWrenchBody(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_WRENCH_BODY);
    }

    public static void addWrenchBodies(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addWrenchBody(m);
        }
    }

    //Pestles
    public static void addPestle(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_PESTLE);
    }

    public static void addPestles(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addPestle(m);
        }
    }

    //Knife Blades
    public static void addKnifeBlade(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_KNIFE_BLADE);
    }

    public static void addKnifeBlades(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addKnifeBlade(m);
        }
    }

    //Butchery Knife Blades
    public static void addButcheryKnifeBlade(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_BUTCHERY_KNIFE_BLADE);
    }

    public static void addButcheryKnifeBlades(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addButcheryKnifeBlade(m);
        }
    }

    //Crowbar Bodies
    public static void addCrowbarBody(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_CROWBAR_BODY);
    }

    public static void addCrowbarBodies(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addCrowbarBody(m);
        }
    }

    //Mining Hammer Heads
    public static void addMiningHammerHead(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_MINING_HAMMER_HEAD);
    }

    public static void addMiningHammerHeads(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addMiningHammerHead(m);
        }
    }

    //Spade Heads
    public static void addSpadeHead(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_SPADE_HEAD);
    }

    public static void addSpadeHeads(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addSpadeHead(m);
        }
    }

    //Scythe Blades
    public static void addScytheBlade(Material material) {
        if (material == null || material.isNull()) {
            return;
        }
        material.addFlags(AAMaterialFlags.GENERATE_SCYTHE_BLADE);
    }

    public static void addScytheBlades(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addScytheBlade(m);
        }
    }

    //Add All Tools(Non-crafting)
    public static void addAllTools(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addSwordBlade(m);
            addPickaxeHead(m);
            addAxeHead(m);
            addShovelHead(m);
            addHoeHead(m);
        }
    }

    //Add All Crafting Tools
    public static void addAllCraftingTools(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addHammerHead(m);
            addFileTip(m);
            addSawBlade(m);
            addWrenchBody(m);
            addPestle(m);
            addKnifeBlade(m);
            addButcheryKnifeBlade(m);
            addCrowbarBody(m);
            addMiningHammerHead(m);
            addSpadeHead(m);
            addScytheBlade(m);
        }
    }

    //Primitive Set
    public static void addPrimitive(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addSwordBlade(m);
            addPickaxeHead(m);
            addAxeHead(m);
            addShovelHead(m);
            addHoeHead(m);
            addSawBlade(m);
            addKnifeBlade(m);
        }
    }

    //Add All
    public static void addAllHeads(Material... materials) {
        if (materials == null) return;
        for (Material m : materials) {
            addSwordBlade(m);
            addPickaxeHead(m);
            addAxeHead(m);
            addShovelHead(m);
            addHoeHead(m);
            addHammerHead(m);
            addFileTip(m);
            addSawBlade(m);
            addWrenchBody(m);
            addPestle(m);
            addKnifeBlade(m);
            addButcheryKnifeBlade(m);
            addCrowbarBody(m);
            addMiningHammerHead(m);
            addSpadeHead(m);
            addScytheBlade(m);
        }
    }
}
