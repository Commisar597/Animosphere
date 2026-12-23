package org.aei.animosphere;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

public class AnimoCommands {

    private static LiteralArgumentBuilder<CommandSourceStack> register(){
        Commands.literal("ae")
                .then(Commands.literal())
    }

    @EventBusSubscriber(modid = Animosphere.MODID)
    public static class AnimoCommandsEventRegister{

        @SubscribeEvent
        public static void commandRegister(RegisterCommandsEvent event)
        {
            event.getDispatcher().register(AnimoCommands.register());
        }

    }

}
