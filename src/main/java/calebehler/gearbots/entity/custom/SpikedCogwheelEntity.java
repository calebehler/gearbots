package calebehler.gearbots.entity.custom;

import calebehler.gearbots.entity.ModEntities;
import com.simibubi.create.AllTags;
import com.simibubi.create.content.equipment.wrench.WrenchItem;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static calebehler.gearbots.item.custom.ModItems.SPIKED_COGWHEEL;

public class SpikedCogwheelEntity extends ThrowableItemProjectile {

    public SpikedCogwheelEntity(EntityType<? extends ThrowableItemProjectile> entityType, Level level) {
        super(entityType, level);
    }

   public SpikedCogwheelEntity(Level level, LivingEntity shooter) {
        super(ModEntities.SPIKED_COGWHEEL.get(), shooter, level);
   }

    public SpikedCogwheelEntity(Level level, double x, double y, double z) {
        super(ModEntities.SPIKED_COGWHEEL.get(), x, y, z, level);
    }

    protected void onHitEntity(EntityHitResult result){
        super.onHitEntity(result);
        result.getEntity().hurt(this.damageSources().thrown(this, this.getOwner()), 1f);
    }

    @Override
    public boolean isAttackable() {
        return true;
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    public float getPickRadius() {
        return super.getPickRadius();
    }

    protected void onHit(HitResult result){
        super.onHit(result);
        if (!this.level().isClientSide()) {
            this.discard();
        }
    }

    @Override
    public boolean deflect(ProjectileDeflection deflection, @Nullable Entity entity, @Nullable Entity owner, boolean deflectedByPlayer) {
        return super.deflect(deflection, entity, owner, deflectedByPlayer);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.getEntity() instanceof Player){
            if (((Player) source.getEntity()).getMainHandItem().getItem() instanceof WrenchItem) {
                this.deflect(ProjectileDeflection.AIM_DEFLECT, source.getEntity(), source.getEntity(), true);
                this.setDeltaMovement(source.getEntity().getLookAngle().scale(1.5F));
                return true;
            }
        }
        return super.hurt(source, amount);
    }


    @Override
    protected Item getDefaultItem() {
        return SPIKED_COGWHEEL.get();
    }

}
