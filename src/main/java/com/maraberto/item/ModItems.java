package com.maraberto.item;

import com.maraberto.MarAberto;
import com.maraberto.entity.ModEntities;
import com.maraberto.power.Power;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MarAberto.MODID);

    private static Item.Properties fruitProps() {
        return new Item.Properties()
                .stacksTo(1)
                .rarity(Rarity.RARE)
                .food(new FoodProperties.Builder()
                        .alwaysEat()
                        .nutrition(2)
                        .saturationMod(0.3F)
                        .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 200), 1.0F)
                        .build());
    }

    public static final RegistryObject<Item> FRUTA_BRASA = ITEMS.register("fruta_brasa",
            () -> new DevilFruitItem(fruitProps(), Power.BRASA));
    public static final RegistryObject<Item> FRUTA_GEADA = ITEMS.register("fruta_geada",
            () -> new DevilFruitItem(fruitProps(), Power.GEADA));
    public static final RegistryObject<Item> FRUTA_ABISMO = ITEMS.register("fruta_abismo",
            () -> new DevilFruitItem(fruitProps(), Power.ABISMO));

    public static final RegistryObject<Item> SOLDADO_NAVAL_SPAWN_EGG = ITEMS.register("soldado_naval_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SOLDADO_NAVAL, 0x1D3557, 0xF1FAEE, new Item.Properties()));
    public static final RegistryObject<Item> ALMIRANTE_SPAWN_EGG = ITEMS.register("almirante_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ALMIRANTE, 0xF1FAEE, 0xE0B000, new Item.Properties()));
}
