package com.maraberto.power;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

/**
 * Os poderes das frutas. Cada jogador pode ter no maximo UM poder.
 * O poder fica salvo nos dados persistentes do jogador (sobrevive a morte).
 */
public enum Power {
    BRASA("brasa", 30),     // fogo
    GEADA("geada", 80),     // gelo
    ABISMO("abismo", 100);  // gravidade

    private static final String KEY = "maraberto_power";
    private static final String COOLDOWN_KEY = "maraberto_power_cd";

    public final String id;
    public final int cooldownTicks;

    Power(String id, int cooldownTicks) {
        this.id = id;
        this.cooldownTicks = cooldownTicks;
    }

    public String nameKey() {
        return "power.maraberto." + id;
    }

    // ---------- armazenamento ----------

    public static Power get(Player player) {
        String stored = player.getPersistentData().getString(KEY);
        for (Power p : values()) {
            if (p.id.equals(stored)) return p;
        }
        return null;
    }

    public static void set(Player player, Power power) {
        player.getPersistentData().putString(KEY, power.id);
    }

    // ---------- uso (rodando no servidor) ----------

    public static void tryUse(ServerPlayer player) {
        Power power = get(player);
        if (power == null) {
            player.displayClientMessage(Component.translatable("message.maraberto.no_power"), true);
            return;
        }

        long now = player.level().getGameTime();
        long readyAt = player.getPersistentData().getLong(COOLDOWN_KEY);
        if (now < readyAt) {
            player.displayClientMessage(Component.translatable("message.maraberto.cooldown"), true);
            return;
        }
        player.getPersistentData().putLong(COOLDOWN_KEY, now + power.cooldownTicks);

        switch (power) {
            case BRASA -> useBrasa(player);
            case GEADA -> useGeada(player);
            case ABISMO -> useAbismo(player);
        }
    }

    /** Bola de fogo na direcao do olhar. */
    private static void useBrasa(ServerPlayer player) {
        Level level = player.level();
        Vec3 look = player.getLookAngle();
        SmallFireball fireball = new SmallFireball(level, player, look.x, look.y, look.z);
        fireball.setPos(player.getX() + look.x, player.getEyeY() - 0.1 + look.y, player.getZ() + look.z);
        level.addFreshEntity(fireball);
        level.playSound(null, player.blockPosition(), SoundEvents.BLAZE_SHOOT, SoundSource.PLAYERS, 1.0F, 1.0F);
    }

    /** Congela e deixa lentos os inimigos por perto, e cria gelo sobre a agua. */
    private static void useGeada(ServerPlayer player) {
        ServerLevel level = player.serverLevel();

        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class,
                player.getBoundingBox().inflate(7), e -> e != player)) {
            e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 120, 4));
            e.setTicksFrozen(Math.max(e.getTicksFrozen(), 200));
            e.hurt(level.damageSources().freeze(), 3.0F);
        }

        BlockPos base = player.blockPosition().below();
        for (int dx = -4; dx <= 4; dx++) {
            for (int dz = -4; dz <= 4; dz++) {
                if (dx * dx + dz * dz > 16) continue;
                BlockPos pos = base.offset(dx, 0, dz);
                if (level.getBlockState(pos).is(Blocks.WATER) && level.getBlockState(pos.above()).isAir()) {
                    level.setBlockAndUpdate(pos, Blocks.FROSTED_ICE.defaultBlockState());
                }
            }
        }

        level.sendParticles(ParticleTypes.SNOWFLAKE, player.getX(), player.getY() + 1, player.getZ(),
                100, 3.0, 1.0, 3.0, 0.05);
        level.playSound(null, player.blockPosition(), SoundEvents.GLASS_BREAK, SoundSource.PLAYERS, 1.0F, 0.6F);
    }

    /** Puxa todo mundo por perto na sua direcao. */
    private static void useAbismo(ServerPlayer player) {
        ServerLevel level = player.serverLevel();
        Vec3 center = player.position();

        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class,
                player.getBoundingBox().inflate(10), e -> e != player)) {
            Vec3 dir = center.subtract(e.position()).normalize().scale(1.4);
            e.setDeltaMovement(dir.x, 0.4, dir.z);
            e.hurtMarked = true;
            e.hurt(level.damageSources().playerAttack(player), 3.0F);
        }

        level.sendParticles(ParticleTypes.REVERSE_PORTAL, player.getX(), player.getY() + 1, player.getZ(),
                120, 2.0, 1.0, 2.0, 0.2);
        level.playSound(null, player.blockPosition(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 0.5F);
    }
}
