package com.maraberto.network;

import com.maraberto.power.Power;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Cliente -> servidor: "apertei a tecla do poder". */
public class UsePowerPacket {

    public static void encode(UsePowerPacket msg, FriendlyByteBuf buf) {
    }

    public static UsePowerPacket decode(FriendlyByteBuf buf) {
        return new UsePowerPacket();
    }

    public static void handle(UsePowerPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> {
            ServerPlayer player = ctx.get().getSender();
            if (player != null) {
                Power.tryUse(player);
            }
        });
        ctx.get().setPacketHandled(true);
    }
}
