package com.maraberto.client;

import com.maraberto.MarAberto;
import com.maraberto.network.PowerNetwork;
import com.maraberto.network.UsePowerPacket;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Eventos do lado do cliente que ficam no barramento do Forge. */
@Mod.EventBusSubscriber(modid = MarAberto.MODID, value = Dist.CLIENT)
public class ClientForgeEvents {

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        while (ModKeys.USE_POWER.consumeClick()) {
            PowerNetwork.CHANNEL.sendToServer(new UsePowerPacket());
        }
    }
}
