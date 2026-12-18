package org.aei.animosphere.ae;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import org.aei.animosphere.datamaps.AnimoDataMaps;

import java.util.Optional;

public record AeEntityState(
        int maxVolume,
        float currentVolume,
        float generation,
        float efficiency,
        float understanding,
        double emitted,
        AeProperties aeProperties,
        CreatureType nature
) {

    public AeEntityState {
        maxVolume = Math.max(0, maxVolume);
        currentVolume = Math.max(currentVolume, 0.0f);
        generation = Mth.clamp(generation, 0.0f, Float.MAX_VALUE);
        efficiency = Mth.clamp(efficiency, 0.0f, 1.0f);
        understanding = Mth.clamp(understanding, 0.0f, 1.0f);
        emitted = Math.max(0.0, emitted);
    }

    public static final Codec<AeEntityState> CODEC = RecordCodecBuilder.create(instance ->
            {
                return instance.group(
                        Codec.intRange(0, Integer.MAX_VALUE).fieldOf("max_volume").forGetter(AeEntityState::maxVolume),
                        Codec.floatRange(0.0f, Float.MAX_VALUE).fieldOf("current_volume").forGetter(AeEntityState::currentVolume),
                        Codec.floatRange(0.0f, Float.MAX_VALUE).fieldOf("generation").forGetter(AeEntityState::generation),
                        Codec.floatRange(0.0f, 1.0f).fieldOf("efficiency").forGetter(AeEntityState::efficiency),
                        Codec.floatRange(0.0f, 1.0f).fieldOf("understanding").forGetter(AeEntityState::understanding),
                        Codec.doubleRange(0.0, Double.MAX_VALUE).fieldOf("emitted").forGetter(AeEntityState::emitted),
                        AeProperties.CODEC.fieldOf("properties").forGetter(AeEntityState::aeProperties),
                        CreatureType.CODEC.fieldOf("nature").forGetter(AeEntityState::nature)
                ).apply(instance, AeEntityState::new);
            }
    );

    public AeEntityState changeMaxVolume(int maxVolume){
        return new AeEntityState(maxVolume, this.currentVolume, this.generation, this.efficiency,
                this.understanding, this.emitted, this.aeProperties, this.nature);
    }

    public AeEntityState changeCurrentVolume(float currentVolume){
        return new AeEntityState(this.maxVolume, currentVolume, this.generation, this.efficiency,
                this.understanding, this.emitted, this.aeProperties, this.nature);
    }

    public AeEntityState changeGeneration(float generation){
        return new AeEntityState(this.maxVolume, this.currentVolume, generation, this.efficiency,
                this.understanding, this.emitted, this.aeProperties, this.nature);
    }

    public AeEntityState changeEmitted(double emitted){
        return new AeEntityState(this.maxVolume, this.currentVolume, this.generation, this.efficiency,
                this.understanding, emitted, this.aeProperties, this.nature);
    }

    public AeEntityState changeUnderstanding(float understanding){
        return new AeEntityState(this.maxVolume, this.currentVolume, this.generation, this.efficiency,
                understanding, this.emitted, this.aeProperties, this.nature);
    }

    public AeEntityState changeEfficiency(float efficiency){
        return new AeEntityState(this.maxVolume, this.currentVolume, this.generation, efficiency,
                this.understanding, this.emitted, this.aeProperties, this.nature);
    }

    public AeEntityState changeAeProperties(AeProperties aeProperties){
        return new AeEntityState(this.maxVolume, this.currentVolume, this.generation, this.efficiency,
                this.understanding, this.emitted, aeProperties, this.nature);
    }

    public AeEntityState changeNature(CreatureType nature){
        return new AeEntityState(this.maxVolume, this.currentVolume, this.generation, this.efficiency,
                this.understanding, this.emitted, this.aeProperties, nature);
    }

    public AeEntityState afterTick(){

        float newCurrentVolume = Math.min(currentVolume + producedPerTick(), maxVolume);
        double counter = emitted + emittedPerTick();

        return new AeEntityState(this.maxVolume, newCurrentVolume, this.generation, this.efficiency,
                this.understanding, counter, this.aeProperties, this.nature) ;
    }

    private float producedPerTick(){
        return maxVolume * generation / 1200;
    }

    public float emittedPerTick(){
        return producedPerTick() * (1 - efficiency);
    }

    public static Optional<AeEntityState> createEntityStateForType(EntityType<?> type, RandomSource random){
        AeProfile profile = BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(type).getData(AnimoDataMaps.PROFILE_DATA);
        if(profile == null){
            return Optional.empty();
        }

        return Optional.of(new AeEntityState(profile.baseMaxVolume(), profile.baseMaxVolume(), profile.generation(),
                0.0f, 0.0f, 0.0,
                profile.aePropertiesTemplate().roll(random, profile.nature()), profile.nature()));
    }
}
