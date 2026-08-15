package com.aetherpulse;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.List;

public class AetherCoreItem extends Item {

    public AetherCoreItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);

        if (!world.isClient) {
            if (user.isSneaking()) {
                // YETENEK 1: Shift + Sağ Tık -> Teleport Dash (Işınlanma)
                Vec3d lookVec = user.getRotationVector();
                Vec3d targetPos = user.getPos().add(lookVec.multiply(10.0)); // 10 blok ileri

                user.teleport(targetPos.x, targetPos.y, targetPos.z, true);
                user.getItemCooldownManager().set(this, 60); // 3 saniye cooldown (60 tick)

                // Ses ve Efekt
                world.playSound(null, user.getBlockPos(), SoundEvents.ENTITY_ENDERMAN_TELEPORT, SoundCategory.PLAYERS, 1.0F, 1.0F);
            } else {
                // YETENEK 2: Sağ Tık -> Şok Dalgası (Geri İtme)
                Box searchBox = user.getBoundingBox().expand(6.0); // 6 blok yarıçap
                List<Entity> targetEntities = world.getOtherEntities(user, searchBox);

                for (Entity entity : targetEntities) {
                    if (entity instanceof LivingEntity) {
                        Vec3d pushDir = entity.getPos().subtract(user.getPos()).normalize().multiply(2.5);
                        entity.addVelocity(pushDir.x, 0.8, pushDir.z);
                        entity.velocityModified = true;
                    }
                }

                user.getItemCooldownManager().set(this, 100); // 5 saniye cooldown (100 tick)

                // Ses
                world.playSound(null, user.getBlockPos(), SoundEvents.ENTITY_GENERIC_EXPLODE, SoundCategory.PLAYERS, 0.8F, 1.2F);
            }
        }

        // Görsel Efektler (Parçacıklar)
        if (world.isClient) {
            for (int i = 0; i < 360; i += 10) {
                double radians = Math.toRadians(i);
                double x = user.getX() + Math.cos(radians) * 3.0;
                double z = user.getZ() + Math.sin(radians) * 3.0;
                world.addParticle(ParticleTypes.ELECTRIC_SPARK, x, user.getY() + 0.5, z, 0, 0.1, 0);
            }
        }

        return TypedActionResult.success(itemStack, world.isClient());
    }

    // Eldeyken Sürekli Çalışan Aura Efekti
    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if (selected && world.isClient && entity instanceof PlayerEntity player) {
            if (world.random.nextFloat() < 0.3f) { // Rastgele aralıklarla parçacık
                world.addParticle(
                    ParticleTypes.PORTAL,
                    player.getX() + (world.random.nextDouble() - 0.5),
                    player.getY() + world.random.nextDouble() * 2,
                    player.getZ() + (world.random.nextDouble() - 0.5),
                    0, 0, 0
                );
            }
        }
    }
}