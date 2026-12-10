package org.aei.animosphere;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import org.aei.animosphere.ae.AeFeature;
import org.aei.animosphere.ae.AeFeatureRegistry;
import org.aei.animosphere.items.ModItems;

@EventBusSubscriber(modid = Animosphere.MODID)
public class AnimosphereLoadingEventHandler {

    @SubscribeEvent
    public static void onLoading(FMLCommonSetupEvent event){
        Animosphere.LOGGER.info("New registry for AE feature is created, and named as "
                + AeFeatureRegistry.AE_FEATURE_REGISTRY_KEY.identifier());

        for (AeFeature f : AeFeatureRegistry.AE_FEATURE_REGISTRY) {
            Animosphere.LOGGER.info(AeFeatureRegistry.AE_FEATURE_REGISTRY.getKey(f) + " is new feature in " + AeFeatureRegistry.AE_FEATURE_REGISTRY_KEY.identifier());
        }
    }

    @SubscribeEvent
    public static void registerAeFeatureRegistries(NewRegistryEvent event){
        event.register(AeFeatureRegistry.AE_FEATURE_REGISTRY);
    }

    @SubscribeEvent
    public static void putItemsToCreativeTab(BuildCreativeModeTabContentsEvent event){
        if(event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES){
            event.accept(ModItems.RESONOMETER);
        }
    }
}
