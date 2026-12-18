package org.aei.animosphere.ae;

import com.mojang.serialization.Codec;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.NonNull;

public enum CreatureType implements StringRepresentable {
    LIVING("living", 0.8f),
    SPIRIT("spirit", 0.2f);

    public static final Codec<CreatureType> CODEC = StringRepresentable.fromEnum(CreatureType::values);
    private final String name;
    private final float emptyChance;

    CreatureType(String name, float emptyChance) {
        this.name = name;
        this.emptyChance = emptyChance;
    }

    @Override
    public @NonNull String getSerializedName() {
        return this.name;
    }

    public float getEmptyChance() {
        return emptyChance;
    }

    public MutableComponent getName() {
        if(this == LIVING) return Component.translatable("nature.animosphere.living");
        if(this == SPIRIT) return Component.translatable("nature.animosphere.spirit");
        return Component.translatable("nature.animosphere.error");
    }
};
