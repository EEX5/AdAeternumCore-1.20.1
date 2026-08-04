package com.EEX5.adaeternumcore.common.data.materials;

import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.*;
import com.gregtechceu.gtceu.api.fluids.FluidBuilder;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKey;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKeys;
import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.common.data.GTMaterials;

import com.EEX5.adaeternumcore.common.data.recipe.generated.CustomMaterialFlagHelper;

import static com.gregtechceu.gtceu.common.data.GTMaterials.*;

public class AAMaterialEdits {
    public static void register() {
    }
    public static void modifyMaterials() {
        CustomMaterialFlagHelper.addAllHeads(
                Bronze, Ultimet, TungstenCarbide, Iron, VanadiumSteel, CobaltBrass, TungstenSteel, Steel, SterlingSilver, BlueSteel, RedSteel, Netherite, WroughtIron, Aluminium, Neutronium, StainlessSteel, Duranium, DamascusSteel, NaquadahAlloy, Titanium, Invar, HSSE, RoseGold
        );
        CustomMaterialFlagHelper.addPrimitive(
                Flint
        );
    }
}
