package org.aei.animosphere.ae;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.aei.animosphere.Animosphere;

import java.util.function.Supplier;

public class AeFeatures {

    public static final DeferredRegister<AeFeature> AE_FEATURES
            = DeferredRegister.create(AeFeatureRegistry.AE_FEATURE_REGISTRY, Animosphere.MODID);

    //public final Supplier<AeFeature> CommingSoon = AE_FEATURES.register("comming_soon", ()-> new AeFeature());

    public static void register(IEventBus animoEventBus){
        AE_FEATURES.register(animoEventBus);
    }
}
