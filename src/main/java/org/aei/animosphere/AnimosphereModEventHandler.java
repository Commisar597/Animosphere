package org.aei.animosphere;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@EventBusSubscriber(modid = Animosphere.MODID)
public class AnimosphereModEventHandler {

    @SubscribeEvent
    public static void onPlayerConnectedToWorld(PlayerEvent.PlayerLoggedInEvent connectionEvent){
        if(connectionEvent.getEntity() instanceof ServerPlayer player){
            player.sendSystemMessage(Component.translatable("animosphere.hi_massage",
                    player.getName().getString()));
        }
    }

}
