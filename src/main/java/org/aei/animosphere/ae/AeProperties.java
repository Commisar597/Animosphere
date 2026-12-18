package org.aei.animosphere.ae;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import org.jspecify.annotations.NonNull;

import java.util.Optional;

public record AeProperties(
        int rgbColour,
        float hardness,
        float density,
        Optional<AeFeature> feature
){
    public AeProperties {
        hardness = Mth.clamp(hardness, 0.0f, 1.0f);
        density = Mth.clamp(density, 0.0f, 1.0f);
    }

    public static final Codec<AeProperties> CODEC = RecordCodecBuilder.create(instance ->
            {
                return instance.group(
                        Codec.intRange(0, 0xFFFFFF).fieldOf("rgb_colour").forGetter(AeProperties::rgbColour),
                        Codec.floatRange(0.0f, 1.0f).fieldOf("hardness").forGetter(AeProperties::hardness),
                        Codec.floatRange(0.0f, 1.0f).fieldOf("density").forGetter(AeProperties::density),
                        AeFeatureRegistry.AE_FEATURE_REGISTRY.byNameCodec().optionalFieldOf("feature").forGetter(AeProperties::feature)
                ).apply(instance, AeProperties::new);
            }
    );

    public AeProperties changeColour(int newRgbColour){
        return new AeProperties(newRgbColour, this.hardness, this.density, this.feature);
    }

    public AeProperties changeHardness(float newHardness){
        return new AeProperties(this.rgbColour, newHardness, this.density, this.feature);
    }

    public AeProperties changeDensity(float newDensity){
        return new AeProperties(this.rgbColour, this.hardness, newDensity, this.feature);
    }

    public AeProperties removeFeature(){
        return new AeProperties(this.rgbColour, this.hardness, this.density, Optional.empty());
    }

    public AeProperties setFeature(@NonNull AeFeature aeFeature){
        return new AeProperties(this.rgbColour, this.hardness, this.density, Optional.of(aeFeature));
    }
}
