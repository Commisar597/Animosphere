package org.aei.animosphere.ae;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import org.aei.animosphere.util.AeRandom;

import java.util.Optional;

public record AePropertiesTemplate(
        Optional<Integer> rgbColour,
        float hardness,
        float density,
        Optional<AeFeature> feature
){
    public AePropertiesTemplate {
        hardness = Mth.clamp(hardness, 0.0f, 1.0f);
        density = Mth.clamp(density, 0.0f, 1.0f);
    }

    public static final Codec<AePropertiesTemplate> CODEC = RecordCodecBuilder.create(instance ->
            {
                return instance.group(
                        Codec.intRange(0, 0xFFFFFF).optionalFieldOf("rgb_colour").forGetter(AePropertiesTemplate::rgbColour),
                        Codec.floatRange(0.0f, 1.0f).fieldOf("hardness").forGetter(AePropertiesTemplate::hardness),
                        Codec.floatRange(0.0f, 1.0f).fieldOf("density").forGetter(AePropertiesTemplate::density),
                        AeFeatureRegistry.AE_FEATURE_REGISTRY.byNameCodec().optionalFieldOf("feature").forGetter(AePropertiesTemplate::feature)
                ).apply(instance, AePropertiesTemplate::new);
            }
    );

    public AeProperties roll(RandomSource random, CreatureType nature){
        return new AeProperties(
                this.rgbColour.orElseGet(() -> random.nextInt(0x1000000)),
                AeRandom.nextSkewedBell(0f, 1f, this.hardness, random),
                AeRandom.nextSkewedBell(0f, 1f, this.density, random),
                this.feature.or(() -> AeFeatures.rollFeature(nature, random))
        );
    }
}
