package org.aei.animosphere.ae;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.aei.animosphere.Animosphere;

public class AeFeatures {

    public static final DeferredRegister<AeFeature> AE_FEATURES
            = DeferredRegister.create(AeFeatureRegistry.AE_FEATURE_REGISTRY, Animosphere.MODID);

    public static final DeferredHolder<AeFeature, AeFeature> FROSTY = AE_FEATURES.register("frosty", AeFeature::new);
    public static final DeferredHolder<AeFeature, AeFeature> SHARP = AE_FEATURES.register("sharp", AeFeature::new);
    public static final DeferredHolder<AeFeature, AeFeature> FLUID = AE_FEATURES.register("fluid", AeFeature::new);
    public static final DeferredHolder<AeFeature, AeFeature> CAUSTIC = AE_FEATURES.register("caustic", AeFeature::new);
    public static final DeferredHolder<AeFeature, AeFeature> SMOULDERING = AE_FEATURES.register("smouldering", AeFeature::new);
    public static final DeferredHolder<AeFeature, AeFeature> AE_STORMY = AE_FEATURES.register("stormy", AeFeature::new);

    public static void register(IEventBus animoEventBus){
        AE_FEATURES.register(animoEventBus);
    }
}
