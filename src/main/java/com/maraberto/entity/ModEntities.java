package com.maraberto.entity;

import com.maraberto.MarAberto;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MarAberto.MODID);

    public static final RegistryObject<EntityType<SoldadoNaval>> SOLDADO_NAVAL = ENTITIES.register("soldado_naval",
            () -> EntityType.Builder.of(SoldadoNaval::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .clientTrackingRange(8)
                    .build(new ResourceLocation(MarAberto.MODID, "soldado_naval").toString()));

    public static final RegistryObject<EntityType<Almirante>> ALMIRANTE = ENTITIES.register("almirante",
            () -> EntityType.Builder.of(Almirante::new, MobCategory.MONSTER)
                    .sized(0.7F, 2.2F)
                    .clientTrackingRange(10)
                    .build(new ResourceLocation(MarAberto.MODID, "almirante").toString()));

    public static void onAttributes(EntityAttributeCreationEvent event) {
        event.put(SOLDADO_NAVAL.get(), SoldadoNaval.createAttributes().build());
        event.put(ALMIRANTE.get(), Almirante.createAttributes().build());
    }
}
