package org.aei.animosphere.ae;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

public class AeFeature {

    @Override
    public String toString() {
        Identifier key = AeFeatureRegistry.AE_FEATURE_REGISTRY.getKey(this);
        if(key == null)
            return "has no AE feature";
        return key.toString();
    }

    public String getFeatureKey(){
        Identifier key = AeFeatureRegistry.AE_FEATURE_REGISTRY.getKey(this);
        if(key == null)
            return "has no AE feature";
        return Util.makeDescriptionId("ae_feature", key);
    }

    public MutableComponent getDescription() {
        Identifier key = AeFeatureRegistry.AE_FEATURE_REGISTRY.getKey(this);
        if(key == null)
            return Component.literal("has no AE feature");
        return Component.translatable(Util.makeDescriptionId("ae_feature", key)) ;
    }
}
