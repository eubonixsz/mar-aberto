package com.maraberto.power;

import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class PowerEvents {

    /** Quando o jogador morre e renasce, ele continua com o poder. */
    @SubscribeEvent
    public void onClone(PlayerEvent.Clone event) {
        Power power = Power.get(event.getOriginal());
        if (power != null) {
            Power.set(event.getEntity(), power);
        }
    }
}
