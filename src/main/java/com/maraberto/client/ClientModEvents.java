package com.maraberto.client;

import com.maraberto.MarAberto;
import com.maraberto.entity.ModEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Eventos do lado do cliente que ficam no barramento do mod. */
@Mod.EventBusSubscriber(modid = MarAberto.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.SOLDADO_NAVAL.get(),
                ctx -> new MarinhaRenderer<>(ctx, "soldado_naval", 1.0F));
        event.registerEntityRenderer(ModEntities.ALMIRANTE.get(),
                ctx -> new MarinhaRenderer<>(ctx, "almirante", 1.25F));
    }

    @SubscribeEvent
    public static void onRegisterKeys(RegisterKeyMappingsEvent event) {
        event.register(ModKeys.USE_POWER);
    }
}
