package org.aei.animosphere.ae;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.entity.PartEntity;
import org.aei.animosphere.datamaps.AnimoDataMaps;
import org.aei.animosphere.util.AeRandom;

import java.util.Optional;

public class AeEntityStateCreator {

    public static Optional<AeEntityState> createEntityStateForType(EntityType<?> type, RandomSource random){
        AeProfile profile = BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(type).getData(AnimoDataMaps.PROFILE_DATA);
        if(profile == null){
            return Optional.empty();
        }

        return Optional.of(new AeEntityState(profile.baseMaxVolume(), profile.baseMaxVolume(), profile.generation(),
                0.0f, 0.0f, 0.0,
                profile.aePropertiesTemplate().roll(random, profile.nature()), profile.nature()));
    }

    public static AeEntityState calculateAeStateForEntity(LivingEntity entity, RandomSource random){
        int ae_volume;
        float health = entity.getMaxHealth();

        if(entity.isMultipartEntity()) {
            PartEntity<?>[] parts = entity.getParts();
            double width = 0;
            double height = 0;
            for (int i = 0; i < parts.length; i++) {
                width += parts[i].getBbWidth();
                height += parts[i].getBbHeight();
            }
            ae_volume =  aeVolumeCalculator(width, height, health);
        }
        else {
            EntityDimensions dimensions = entity.getType().getDimensions();
            ae_volume = aeVolumeCalculator(dimensions.width(), dimensions.height(), health);
        }

        return new AeEntityState(ae_volume, (float) ae_volume,  AeRandom.nextSkewedBell(0.02f, 0.17f, 0.09f, random),
                0.0f, 0.0f, 0.0,
                new AeProperties(random.nextInt(0x1000000),
                        AeRandom.nextSkewedBell(0f, 1f, random.nextInt((1 << 24) + 1) / (float) (1 << 24), random),
                        AeRandom.nextSkewedBell(0f, 1f, random.nextInt((1 << 24) + 1) / (float) (1 << 24), random),
                        AeFeatures.rollFeature(CreatureType.LIVING, random)), CreatureType.LIVING);
    }

    private static int aeVolumeCalculator(double width, double height, float health) {
        return (int) (1.5 * Math.pow(health, 1.08) * (1 + 0.438 * Math.log10(1 + width * width * height)));
    }

}
