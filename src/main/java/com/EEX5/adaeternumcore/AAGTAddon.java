package com.EEX5.adaeternumcore;

import com.gregtechceu.gtceu.api.addon.GTAddon;
import com.gregtechceu.gtceu.api.addon.IGTAddon;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;

@GTAddon
public class AAGTAddon implements IGTAddon {

    @Override
    public GTRegistrate getRegistrate() {
        return Adaeternumcore.AAREGISTRATE;
    }

    @Override
    public void initializeAddon() {

    }

    @Override
    public String addonModId() {
        return Adaeternumcore.MODID;
    }
}