package org.aei.animosphere.ae;

import net.minecraft.resources.Identifier;

public class AeFeature {

    @Override
    public String toString() {
        Identifier key = AeFeatureRegistry.AE_FEATURE_REGISTRY.getKey(this);
        if(key == null)
            return "has no AE feature";
        return key.toString();
    }
}
