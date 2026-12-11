package org.aei.animosphere.datamaps;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.registries.datamaps.DataMapType;
import org.aei.animosphere.Animosphere;
import org.aei.animosphere.ae.AeProfile;

public class AnimoDataMaps {

    public static final DataMapType<EntityType<?>, AeProfile> PROFILE_DATA = DataMapType.builder(
            Identifier.fromNamespaceAndPath(Animosphere.MODID, "profile_data"),
            Registries.ENTITY_TYPE,
            AeProfile.CODEC
    ).build();

}
