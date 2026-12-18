package org.aei.animosphere;

import net.minecraft.util.RandomSource;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import org.aei.animosphere.ae.AeEntityState;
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

        AeEntityState.createEntityStateForType(target.getType(), RandomSource.create())
                .ifPresent(aeEntityState -> target.setData(AnimoDataAttachments.AE_STATE, aeEntityState));
    }

}
