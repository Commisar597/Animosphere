package org.aei.animosphere.util;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;

public class AeEligibility {

    public static boolean canHaveAe(Entity entity){
        if(entity instanceof LivingEntity checked){
            return checked.getType().getCategory() != MobCategory.MISC;
        }
        return false;
    }

}
