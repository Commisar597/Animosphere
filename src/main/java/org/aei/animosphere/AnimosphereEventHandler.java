package org.aei.animosphere;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import org.aei.animosphere.items.ModItems;

@EventBusSubscriber(modid = Animosphere.MODID)
public class AnimosphereEventHandler{

    @SubscribeEvent
    public static void onPlayerConnectedToWorld(PlayerEvent.PlayerLoggedInEvent connectionEvent){
        if(connectionEvent.getEntity() instanceof ServerPlayer player){
            player.sendSystemMessage(Component.translatable("animosphere.hi_massage",
                    player.getName().getString()));
        }
    }

    @SubscribeEvent
    public static void onDaHzZachem(FMLCommonSetupEvent event){
        Animosphere.LOGGER.info("Vot budu smotret' chto eto i zachem " + event.toString());
    }

    @SubscribeEvent
    public static void putItemsToCreativeTab(BuildCreativeModeTabContentsEvent event){
        if(event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES){
            event.accept(ModItems.RESONOMETER);
        }
    }
}
