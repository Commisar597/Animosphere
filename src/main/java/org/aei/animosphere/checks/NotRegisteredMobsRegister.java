package org.aei.animosphere.checks;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import org.aei.animosphere.Animosphere;

import java.util.HashSet;
import java.util.Set;

public class NotRegisteredMobsRegister {

    private static final Set<EntityType<?>> MISSING = new HashSet<>();

    public static void check(EntityType<?> type) {
        if (MISSING.add(type)) {
            Animosphere.LOGGER.warn("{} has no AE profile, using a computed one", BuiltInRegistries.ENTITY_TYPE.getKey(type));
        }
    }

    public static void clear(){
        MISSING.clear();
    }
}
