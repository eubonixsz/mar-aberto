package com.maraberto;

import com.maraberto.entity.ModEntities;
import com.maraberto.item.ModItems;
import com.maraberto.item.ModTabs;
import com.maraberto.network.PowerNetwork;
import com.maraberto.power.PowerEvents;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MarAberto.MODID)
public class MarAberto {
    public static final String MODID = "maraberto";

    public MarAberto() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.ITEMS.register(modBus);
        ModEntities.ENTITIES.register(modBus);
        ModTabs.TABS.register(modBus);

        modBus.addListener(ModEntities::onAttributes);

        PowerNetwork.register();
        MinecraftForge.EVENT_BUS.register(new PowerEvents());
    }
}
