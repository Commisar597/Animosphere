package org.aei.animosphere.ae;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Mth;

public record  AeProfile (
    int baseMaxVolume,
    float generation,
    AePropertiesTemplate aePropertiesTemplate,
    CreatureType nature
){

    public AeProfile{
        generation = Mth.clamp(generation, 0.0f, 1.0f);
    }

    public static final Codec<AeProfile> CODEC = RecordCodecBuilder.create(aeProfileInstance ->
            {
                return aeProfileInstance.group(
                        Codec.intRange(1, Integer.MAX_VALUE).fieldOf("base_max_volume").forGetter(AeProfile::baseMaxVolume),
                        Codec.floatRange(0.0f, 1.0f).fieldOf("generation").forGetter(AeProfile::generation),
                        AePropertiesTemplate.CODEC.fieldOf("properties").forGetter(AeProfile::aePropertiesTemplate),
                        CreatureType.CODEC.optionalFieldOf("nature", CreatureType.LIVING).forGetter(AeProfile::nature)
                ).apply(aeProfileInstance, AeProfile::new);
            }
    );

    public AeProfile changeNature(CreatureType nature){
        return new AeProfile(this.baseMaxVolume, this.generation, this.aePropertiesTemplate, nature);
    }

    public AeProfile changeProperties(AePropertiesTemplate aeProperties){
        return new AeProfile(this.baseMaxVolume, this.generation, aeProperties, this.nature);
    }


    public AeProfile changeGeneration(float generation){
        return new AeProfile(this.baseMaxVolume, generation, this.aePropertiesTemplate, this.nature);
    }

    public AeProfile changeBaseMaxVolume(int baseMaxVolume){
        return new AeProfile(baseMaxVolume, this.generation, this.aePropertiesTemplate, this.nature);
    }
}
