package calebehler.gearbots.entity.custom;

import calebehler.gearbots.entity.ModEntities;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;

import static calebehler.gearbots.item.custom.ModItems.SPIKED_COGWHEEL;

public class SpikedCogwheelEntity extends ThrowableItemProjectile {

    public SpikedCogwheelEntity(EntityType<? extends ThrowableItemProjectile> entityType, Level level) {
        super(entityType, level);
    }

   public SpikedCogwheelEntity(Level level, LivingEntity shooter) {
        super(ModEntities.SPIKED_COGWHEEL.get(), shooter, level);
   }

    public SpikedCogwheelEntity(Level level, double x, double y, double z) {
        super(EntityType.EGG, x, y, z, level);
    }

    protected void onHitEntity(EntityHitResult result){
        super.onHitEntity(result);
        result.getEntity().hurt(this.damageSources().thrown(this, this.getOwner()), 1f);
    }

    protected void onHit(HitResult result){
        super.onHit(result);
        if (!this.level().isClientSide()) {
            this.discard();
        }
    }

    @Override
    protected Item getDefaultItem() {
        return SPIKED_COGWHEEL.get();
    }

}
