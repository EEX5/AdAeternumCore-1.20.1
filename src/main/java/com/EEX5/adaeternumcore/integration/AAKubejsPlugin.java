package com.EEX5.adaeternumcore.integration;

import com.EEX5.adaeternumcore.api.AAMaterialFlags;
import dev.latvian.mods.kubejs.KubeJSPlugin;
import dev.latvian.mods.kubejs.script.BindingsEvent;

public class AAKubejsPlugin extends KubeJSPlugin {
    @Override
    public void initStartup() {
        super.initStartup();
    }
    @Override
    public void registerBindings(BindingsEvent event){
        super.registerBindings(event);
        event.add("AAMaterialFlags", AAMaterialFlags.class);
    }
}
