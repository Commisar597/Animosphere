package org.aei.animosphere.ae;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.RegistryBuilder;
import org.aei.animosphere.Animosphere;

public class AeFeatureRegistry{

    public static final ResourceKey<Registry<AeFeature>> AE_FEATURE_REGISTRY_KEY =
            ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath(Animosphere.MODID, "ae_feature"));
    public static final Registry<AeFeature> AE_FEATURE_REGISTRY = new RegistryBuilder<>(AE_FEATURE_REGISTRY_KEY)
            .sync(true)
            .create();
}
