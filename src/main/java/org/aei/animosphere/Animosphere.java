package org.aei.animosphere;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.aei.animosphere.items.Resonometer;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;

@Mod(Animosphere.MODID)
public class Animosphere {
    public static final String MODID = "animosphere";
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredItem<Resonometer> RESONOMETER = ITEMS.registerItem("resonometer",
            Resonometer::new, p -> p.stacksTo(1));

    public Animosphere(IEventBus animoEventBus) {
        ITEMS.register(animoEventBus);

        LOGGER.info("Mod is alive ha-ha! And it saying Hi to you)");
    }


}
