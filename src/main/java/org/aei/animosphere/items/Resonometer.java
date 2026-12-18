package org.aei.animosphere.items;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.aei.animosphere.Animosphere;
import org.aei.animosphere.ae.AeEntityState;
import org.aei.animosphere.ae.AeProfile;
import org.aei.animosphere.dataattachments.AnimoDataAttachments;
import org.aei.animosphere.datamaps.AnimoDataMaps;
import org.jspecify.annotations.NonNull;

import java.util.Locale;

public class Resonometer extends Item {

    public Resonometer(Properties properties) {
        super(properties);
    }

    @Override
    public @NonNull InteractionResult use(Level level, @NonNull Player player, @NonNull InteractionHand hand) {

        if (!level.isClientSide()) {
            player.sendSystemMessage(Component.literal("Тишина…"));
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public @NonNull InteractionResult interactLivingEntity(@NonNull ItemStack itemStack, Player player,
                                                           @NonNull LivingEntity target, @NonNull InteractionHand type) {
        if(!player.level().isClientSide()){
            AeProfile profile;
            AeEntityState targetState;

            if(target.getExistingData(AnimoDataAttachments.AE_STATE).isPresent()) {
                targetState = target.getExistingData(AnimoDataAttachments.AE_STATE).get();

                int rgb = targetState.aeProperties().rgbColour() & 0xFFFFFF;

                Component colorComponent = Component.literal(String.format("#%06X", rgb))
                        .withStyle(style -> style.withColor(TextColor.fromRgb(rgb)));

                player.sendSystemMessage(Component.translatable("item.animosphere.resonometer.state_data_message",
                        target.getType().getDescription(), targetState.nature().getName(),
                        Math.round((double) targetState.currentVolume()), targetState.maxVolume(),
                        formatPercent(targetState.generation()), formatPercent(targetState.efficiency()),
                        formatPercent(targetState.understanding()), targetState.emitted(),
                        formatPercent(targetState.aeProperties().hardness()), formatPercent(targetState.aeProperties().density()),
                        colorComponent
                ));

                targetState.aeProperties().feature().ifPresent(feature ->
                        player.sendSystemMessage(Component.translatable(
                                "item.animosphere.resonometer.feature_message",
                                feature.getDescription()
                        ))
                );
            }
            else {
                profile = BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(target.getType()).getData(AnimoDataMaps.PROFILE_DATA);
                if (profile == null) {
                    player.sendSystemMessage(Component.translatable("item.animosphere.resonometer.no_data_message",
                            target.getType().getDescription()));
                } else {
                    player.sendSystemMessage(Component.translatable("item.animosphere.resonometer.data_message",
                            target.getType().getDescription(), profile.baseMaxVolume(),
                            formatPercent(profile.generation()), formatPercent(profile.aePropertiesTemplate().hardness()),
                            formatPercent(profile.aePropertiesTemplate().density())));

                    profile.aePropertiesTemplate().feature().ifPresent(feature ->
                            player.sendSystemMessage(Component.translatable(
                                    "item.animosphere.resonometer.feature_message",
                                    feature.getDescription()
                            ))
                    );
                }
            }

            Animosphere.LOGGER.info(target.getExistingData(AnimoDataAttachments.AE_STATE).toString());
        }
        return InteractionResult.SUCCESS;
    }

    private static String formatPercent(double value) {
        return String.format(Locale.ROOT, "%.0f%%", value * 100);
    }
}
