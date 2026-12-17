package org.aei.animosphere.items;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.aei.animosphere.Animosphere;
import org.aei.animosphere.ae.AeProfile;
import org.aei.animosphere.dataattachments.AnimoDataAttachments;
import org.aei.animosphere.datamaps.AnimoDataMaps;
import org.jspecify.annotations.NonNull;

import java.util.Locale;
import java.util.Objects;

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
            AeProfile profile = BuiltInRegistries.ENTITY_TYPE.wrapAsHolder(target.getType()).getData(AnimoDataMaps.PROFILE_DATA);
            if(profile == null){
                player.sendSystemMessage(Component.translatable("item.animosphere.resonometer.no_data_message",
                        target.getType().getDescription()));
            } else {
                player.sendSystemMessage(Component.translatable("item.animosphere.resonometer.data_message",
                        target.getType().getDescription(), profile.baseMaxVolume(),
                        formatPercent(profile.generation()), formatPercent(profile.aeProperties().hardness()),
                        formatPercent(profile.aeProperties().density())));

                profile.aeProperties().feature().ifPresent(feature ->
                        player.sendSystemMessage(Component.translatable(
                                "item.animosphere.resonometer.feature_message",
                                feature.getDescription()
                        ))
                );

            }
            Animosphere.LOGGER.info(target.getExistingData(AnimoDataAttachments.AE_STATE).toString());
        }
        return InteractionResult.SUCCESS;
    }

    private static String formatPercent(double value) {
        return String.format(Locale.ROOT, "%.0f%%", value * 100);
    }
}
