package org.aei.animosphere.items;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.aei.animosphere.Animosphere;

public class ModItems {

    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Animosphere.MODID);

    public static final DeferredItem<Resonometer> RESONOMETER = ITEMS.registerItem("resonometer",
            Resonometer::new, p -> p.stacksTo(1));

    public static void register(IEventBus animoEventBus){
        ITEMS.register(animoEventBus);
    }
}