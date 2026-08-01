package com.EEX5.adaeternumcore.datagen;

import com.EEX5.adaeternumcore.datagen.lang.AALangHandler;
import com.EEX5.adaeternumcore.datagen.lang.AAMachineLangHandler;
import com.EEX5.adaeternumcore.datagen.lang.AAMaterialLangHandler;
import com.tterrag.registrate.providers.ProviderType;

import static com.EEX5.adaeternumcore.AARegistries.REGISTRATE;

public class AADatagen {

    public static void init() {
        REGISTRATE.addDataGenerator(ProviderType.LANG, AALangHandler::init);
        REGISTRATE.addDataGenerator(ProviderType.LANG, AAMachineLangHandler::init);
        REGISTRATE.addDataGenerator(ProviderType.LANG, AAMaterialLangHandler::init);
    }
}
