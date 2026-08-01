package com.EEX5.adaeternumcore.datagen.lang;

import com.tterrag.registrate.providers.RegistrateLangProvider;

public class AAMaterialLangHandler {

    public static void init(RegistrateLangProvider provider) {
        //Tag Prefix
        provider.add("tagprefix.swordblade", "%s Sword Blade");
        provider.add("tagprefix.pickaxehead", "%s Pickaxe Head");
        provider.add("tagprefix.axehead", "%s Axe Head");
        provider.add("tagprefix.shovelhead", "%s Shovel Head");
        provider.add("tagprefix.hoehead", "%s Hoe Head");

        //Materials
        provider.add("material.adaeternumcore.nitinol", "Nitinol");
    }
}
