package org.aei.animosphere.util;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import org.aei.animosphere.Animosphere;

public class AeEligibility {

    private static final TagKey<EntityType<?>> NO_AE = TagKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Animosphere.MODID, "no_ae"));

    public static boolean canHaveAe(Entity entity){
        return entity instanceof LivingEntity
                && !BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(entity.getType()).is(NO_AE);
    }

}
