package org.aei.animosphere;

import net.neoforged.bus.api.IEventBus;
import org.aei.animosphere.ae.AeFeatures;
import org.aei.animosphere.dataattachments.AnimoDataAttachments;
import org.aei.animosphere.items.ModItems;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.common.Mod;

@Mod(Animosphere.MODID)
public class Animosphere {
    public static final String MODID = "animosphere";

    public static final Logger LOGGER = LogUtils.getLogger();

    public Animosphere(IEventBus animoEventBus) {
        ModItems.register(animoEventBus);
        AeFeatures.register(animoEventBus);
        AnimoDataAttachments.register(animoEventBus);
    }


}
