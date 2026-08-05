package com.EEX5.adaeternumcore;

import com.EEX5.adaeternumcore.api.AAMaterialFlags;
import com.EEX5.adaeternumcore.common.data.materials.AACustomMaterials;
import com.EEX5.adaeternumcore.common.data.materials.AAMaterialEdits;
import com.EEX5.adaeternumcore.common.data.materials.AAMaterialSets;
import com.EEX5.adaeternumcore.datagen.AADatagen;
import com.EEX5.adaeternumcore.init.ClientProxy;
import com.EEX5.adaeternumcore.init.CommonProxy;
import com.EEX5.adaeternumcore.item.AAItems;
import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.api.data.chemical.material.event.MaterialEvent;
import com.gregtechceu.gtceu.api.data.chemical.material.event.MaterialRegistryEvent;
import com.gregtechceu.gtceu.api.data.chemical.material.event.PostMaterialEvent;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialIconSet;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;
import com.gregtechceu.gtceu.api.sound.SoundEntry;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static com.EEX5.adaeternumcore.AARegistries.REGISTRATE;

@Mod(Adaeternumcore.MODID)
@SuppressWarnings("removal")
public class Adaeternumcore {

    public static final String MODID = "adaeternumcore";
    public static final Logger LOGGER = LogManager.getLogger();
    public static GTRegistrate AAREGISTRATE = GTRegistrate.create(Adaeternumcore.MODID);

    public Adaeternumcore() {
        init();
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        AAItems.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::clientSetup);

        modEventBus.addGenericListener(MaterialIconSet.class, this::registerMaterialIconSets);

        modEventBus.addListener(this::addMaterialRegistries);
        modEventBus.addListener(this::addMaterials);
        modEventBus.addListener(this::modifyMaterials);

        modEventBus.addGenericListener(GTRecipeType.class, this::registerRecipeTypes);
        modEventBus.addGenericListener(MachineDefinition.class, this::registerMachines);
        modEventBus.addGenericListener(SoundEntry.class, this::registerSounds);

        MinecraftForge.EVENT_BUS.register(this);
        DistExecutor.unsafeRunForDist(() -> ClientProxy::new, () -> CommonProxy::new);


    }

    public static void init() {
        REGISTRATE.registerRegistrate();
        AAMaterialFlags.init();
        AADatagen.init();
    }


    private void commonSetup(final FMLCommonSetupEvent event) {
    }

    private void clientSetup(final FMLClientSetupEvent event) {
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MODID, path);
    }

    public void registerMaterialIconSets(GTCEuAPI.RegisterEvent<String, MaterialIconSet> event) {
        AAMaterialSets.init();
    }

    private void addMaterialRegistries(MaterialRegistryEvent event) {
        GTCEuAPI.materialManager.createRegistry(Adaeternumcore.MODID);
    }

    private void addMaterials(MaterialEvent event) {
        AAMaterialEdits.register();
        AACustomMaterials.register();
    }

    private void modifyMaterials(PostMaterialEvent event) {
        AAMaterialEdits.modifyMaterials();
    }

    private void registerRecipeTypes(GTCEuAPI.RegisterEvent<ResourceLocation, GTRecipeType> event) {

    }

    private void registerMachines(GTCEuAPI.RegisterEvent<ResourceLocation, MachineDefinition> event) {
    }

    public void registerSounds(GTCEuAPI.RegisterEvent<ResourceLocation, SoundEntry> event) {
    }
}
