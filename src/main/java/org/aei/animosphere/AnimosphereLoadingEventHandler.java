package org.aei.animosphere;

import com.google.gson.JsonElement;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import org.aei.animosphere.ae.AeFeature;
import org.aei.animosphere.ae.AeFeatureRegistry;
import org.aei.animosphere.ae.AeFeatures;
import org.aei.animosphere.ae.AeProperties;
import org.aei.animosphere.items.ModItems;

import java.util.Optional;

@EventBusSubscriber(modid = Animosphere.MODID)
public class AnimosphereLoadingEventHandler {

//    @SubscribeEvent
//    public static void onLoading(FMLCommonSetupEvent event){
//        Animosphere.LOGGER.info("New registry for AE feature is created, and named as "
//                + AeFeatureRegistry.AE_FEATURE_REGISTRY_KEY.identifier());
//
//        for (AeFeature f : AeFeatureRegistry.AE_FEATURE_REGISTRY) {
//            Animosphere.LOGGER.info(AeFeatureRegistry.AE_FEATURE_REGISTRY.getKey(f) + " is new feature in " + AeFeatureRegistry.AE_FEATURE_REGISTRY_KEY.identifier());
//        }
//
//        AeProperties cow1 = new AeProperties(1235, 0.5f, 1.0f, AeFeatures.FLUID.asOptional());
//        AeProperties cow2 = new AeProperties(1235, 0.5f, 1.0f, Optional.empty());
//
//        Animosphere.LOGGER.info("cow 1: " + cow1 + " - at start");
//        Animosphere.LOGGER.info("cow 2: " + cow2 + " - at start");
//
//        DataResult<JsonElement> cow1Json = AeProperties.CODEC.encodeStart(JsonOps.INSTANCE, cow1);
//        DataResult<JsonElement> cow2Json = AeProperties.CODEC.encodeStart(JsonOps.INSTANCE, cow2);
//
//
//        Animosphere.LOGGER.info("cow 1: " + cow1Json.toString() + " - as JSON");
//        Animosphere.LOGGER.info("cow 2: " + cow2Json.toString() + " - as JSON");
//
//        AeProperties cow1FromJson = AeProperties.CODEC.parse(JsonOps.INSTANCE, cow1Json.getOrThrow()).getOrThrow();
//        AeProperties cow2FromJson = AeProperties.CODEC.parse(JsonOps.INSTANCE, cow2Json.getOrThrow()).getOrThrow();
//
//        Animosphere.LOGGER.info("cow 1: " + cow1FromJson.toString() + " - after the all steps");
//        Animosphere.LOGGER.info("cow 2: " + cow2FromJson.toString() + " - after the all steps");
//    }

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
