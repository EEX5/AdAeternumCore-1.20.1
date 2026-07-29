
package com.EEX5.adaeternumcore.data;


import com.EEX5.adaeternumcore.item.AAItems;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.FluidProperty;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.data.chemical.material.stack.MaterialEntry;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gregtechceu.gtceu.common.data.GTRecipeCategories;
import com.gregtechceu.gtceu.config.ConfigHolder;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraftforge.fluids.FluidStack;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

import static com.EEX5.adaeternumcore.api.AATagPrefix.swordblade;
import static com.gregtechceu.gtceu.api.GTValues.L;
import static com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlags.IS_MAGNETIC;
import static com.gregtechceu.gtceu.common.data.GTRecipeTypes.FLUID_SOLIDFICATION_RECIPES;

public final class AARecipes {

    public static void run(@NotNull Consumer<FinishedRecipe> provider, @NotNull Material material) {

        castSwordBlade(provider,material);
        castPickaxeHead(provider,material);
        castAxeHead(provider,material);
        castShovelHead(provider,material);
        castHoeHead(provider,material);

    }
    private static void castSwordBlade(@NotNull Consumer<FinishedRecipe> provider, @NotNull Material material) {
        if (!material.shouldGenerateRecipesFor(swordblade) || !material.hasProperty(PropertyKey.INGOT) || !material.hasProperty(PropertyKey.FLUID)) {
            return;
        }
        var magMaterial = material.hasFlag(IS_MAGNETIC) ?
                material.getProperty(PropertyKey.INGOT).getMacerateInto() : material;
        FluidStack fluidStack = material.getProperty(PropertyKey.FLUID).solidifiesFrom(L);

        FLUID_SOLIDFICATION_RECIPES.recipeBuilder("solidifier_cast_" + material.getName() + "_into_sword_blade")
                .EUt(20).duration((int) material.getMass()*2)
                .notConsumable(AAItems.STEEL_SWORD_BLADE_MOLD)
                .inputFluids(fluidStack)
                .outputItems(swordblade, magMaterial)
                .save(provider);
    }
    private static void castPickaxeHead(@NotNull Consumer<FinishedRecipe> provider, @NotNull Material material) {

    }
    private static void castAxeHead(@NotNull Consumer<FinishedRecipe> provider, @NotNull Material material) {

    }
    private static void castShovelHead(@NotNull Consumer<FinishedRecipe> provider, @NotNull Material material) {

    }
    private static void castHoeHead(@NotNull Consumer<FinishedRecipe> provider, @NotNull Material material) {

    }


}
