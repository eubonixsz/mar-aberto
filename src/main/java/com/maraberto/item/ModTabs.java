package com.maraberto.item;

import com.maraberto.MarAberto;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MarAberto.MODID);

    public static final RegistryObject<CreativeModeTab> MAR_ABERTO = TABS.register("maraberto",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.maraberto"))
                    .icon(() -> new ItemStack(ModItems.FRUTA_BRASA.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.FRUTA_BRASA.get());
                        output.accept(ModItems.FRUTA_GEADA.get());
                        output.accept(ModItems.FRUTA_ABISMO.get());
                        output.accept(ModItems.SOLDADO_NAVAL_SPAWN_EGG.get());
                        output.accept(ModItems.ALMIRANTE_SPAWN_EGG.get());
                    })
                    .build());
}
