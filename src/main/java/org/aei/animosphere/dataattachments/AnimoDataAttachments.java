package org.aei.animosphere.dataattachments;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.aei.animosphere.Animosphere;
import org.aei.animosphere.ae.AeEntityState;
import org.aei.animosphere.ae.AeProperties;
import org.aei.animosphere.ae.CreatureType;

import java.util.Optional;
import java.util.function.Supplier;

public class AnimoDataAttachments {

    public static final DeferredRegister<AttachmentType<?>> ANIMO_ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, Animosphere.MODID);

    public static final Supplier<AttachmentType<AeEntityState>> AE_STATE = ANIMO_ATTACHMENT_TYPES.register(
            "ae_state", () -> AttachmentType.builder(()
                            -> new AeEntityState(0, 0.0f, 0.0f,
                            0.0f, 0.0f, 0.0,
                            new AeProperties(0, 0, 0, Optional.empty()),
                            CreatureType.LIVING))
                    .serialize(AeEntityState.CODEC.fieldOf("ae_state"))
                    .build()
    );

    public static void register(IEventBus animoEventBus){
        ANIMO_ATTACHMENT_TYPES.register(animoEventBus);
    }

}
