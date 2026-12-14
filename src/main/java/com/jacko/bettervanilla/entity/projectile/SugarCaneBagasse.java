package com.jacko.bettervanilla.entity.projectile;

import com.jacko.bettervanilla.entity.BVEntities;
import com.jacko.bettervanilla.item.BVItems;

import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntityEvent.Value;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class SugarCaneBagasse extends ThrowableItemProjectile {
    public SugarCaneBagasse(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }
    
    public SugarCaneBagasse(
            Level level,
            LivingEntity owner,
            ItemStack itemStack
    ) {
        super(BVEntities.SUGAR_CANE_BAGASSE, owner, level, itemStack);
    }

    public SugarCaneBagasse(
            Level level,
            double x, double y, double z,
            ItemStack itemStack
    ) {
        super(BVEntities.SUGAR_CANE_BAGASSE, x, y, z, level, itemStack);
    }

    @Override
    protected Item getDefaultItem() {
        return BVItems.SUGAR_CANE_BAGASSE;
    }

    private ParticleOptions getParticle() {
		ItemStack item = this.getItem();
		return item.isEmpty() ? ParticleTypes.ITEM_SNOWBALL : new ItemParticleOption(ParticleTypes.ITEM, ItemStackTemplate.fromNonEmptyStack(item));
	}

    @Override
    public void handleEntityEvent(@Value byte id) {
        if (id == 3) {
			ParticleOptions particle = this.getParticle();

			for (int i = 0; i < 8; i++) {
				this.level().addParticle(particle, this.getX(), this.getY(), this.getZ(), 0.0, 0.0, 0.0);
			}
		}
    }

    @Override
    protected void onHitEntity(final EntityHitResult hitResult) {
        super.onHitEntity(hitResult);

        if (this.level() instanceof ServerLevel serverLevel) {
            hitResult.getEntity().hurtServer(
                serverLevel,
                this.damageSources().thrown(this, this.getOwner()),
                1.0F
            );
        }
    }

    @Override
    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);

        if (!level().isClientSide()) {
            this.level().broadcastEntityEvent(this, (byte)3);
            this.discard();
        }
    }
}
