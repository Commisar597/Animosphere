package org.aei.animosphere;

import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.registries.datamaps.DataMapsUpdatedEvent;
import org.aei.animosphere.ae.AeEntityState;
import org.aei.animosphere.ae.AeEntityStateCreator;
import org.aei.animosphere.checks.NotRegisteredMobsRegister;
import org.aei.animosphere.dataattachments.AnimoDataAttachments;
import org.aei.animosphere.util.AeEligibility;

@EventBusSubscriber(modid = Animosphere.MODID)
public class AnimoGameEvents {

    @SubscribeEvent
    public static void onSpawningNewEntity(EntityJoinLevelEvent event){
        if(event.getLevel().isClientSide()) return;

        var target = event.getEntity();

        if(!AeEligibility.canHaveAe(target)) return;
        if(target.hasData(AnimoDataAttachments.AE_STATE)) return;

        AeEntityState state = AeEntityStateCreator.createEntityStateForType(target.getType(), target.getRandom())
                .orElseGet(() -> {
                    NotRegisteredMobsRegister.check(target.getType());
                    return AeEntityStateCreator.calculateAeStateForEntity((LivingEntity) target, target.getRandom());
                });
        target.setData(AnimoDataAttachments.AE_STATE, state);
    }

    @SubscribeEvent
    public static void onDataPacksReload (DataMapsUpdatedEvent event)
    {
        NotRegisteredMobsRegister.clear();
    }

}
