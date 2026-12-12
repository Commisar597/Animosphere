package org.aei.animosphere;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import net.neoforged.neoforge.registries.datamaps.RegisterDataMapTypesEvent;
import org.aei.animosphere.ae.AeFeatureRegistry;
import org.aei.animosphere.datamaps.AnimoDataMaps;
import org.aei.animosphere.items.ModItems;

@EventBusSubscriber(modid = Animosphere.MODID)
public class AnimoModBusEvents {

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

    @SubscribeEvent
    public static void registerDataMapTypes(RegisterDataMapTypesEvent event) {
        event.register(AnimoDataMaps.PROFILE_DATA);
    }
}
