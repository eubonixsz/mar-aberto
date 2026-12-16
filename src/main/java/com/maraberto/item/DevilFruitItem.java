package com.maraberto.item;

import com.maraberto.power.Power;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/** Fruta misteriosa: quem come ganha um poder. So da pra ter UM poder. */
public class DevilFruitItem extends Item {
    private final Power power;

    public DevilFruitItem(Properties properties, Power power) {
        super(properties);
        this.power = power;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (Power.get(player) != null) {
            if (!level.isClientSide) {
                player.displayClientMessage(Component.translatable("message.maraberto.already_has_power"), true);
            }
            return InteractionResultHolder.fail(player.getItemInHand(hand));
        }
        return super.use(level, player, hand);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (!level.isClientSide && entity instanceof ServerPlayer player) {
            Power.set(player, power);
            player.displayClientMessage(
                    Component.translatable("message.maraberto.got_power", Component.translatable(power.nameKey())),
                    false);
        }
        return super.finishUsingItem(stack, level, entity);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.maraberto.fruit").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("tooltip.maraberto." + power.id).withStyle(ChatFormatting.GOLD));
    }
}
