package org.aei.animosphere.ae;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Mth;

public record AeProperties(
        int rgbColour,
        float hardness,
        float density
){
    public static final Codec<AeProperties> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.INT.fieldOf("rgbColour").forGetter(AeProperties::rgbColour),
                    Codec.FLOAT.fieldOf("hardness").forGetter(AeProperties::hardness),
                    Codec.FLOAT.fieldOf("density").forGetter(AeProperties::density)
            ).apply(instance, AeProperties::new)
    );

    public AeProperties {
        hardness = Mth.clamp(hardness, 0.0f, 1.0f);
        density = Mth.clamp(density, 0.0f, 1.0f);
    }

    public AeProperties changeColour(int newRgbColour){
        return new AeProperties(newRgbColour, this.hardness, this.density);
    }

    public AeProperties changeHardness(float newHardness){
        return new AeProperties(this.rgbColour, newHardness, this.density);
    }

    public AeProperties changeDensity(float newDensity){
        return new AeProperties(this.rgbColour, this.hardness, newDensity);
    }
}
