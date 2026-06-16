package calebehler.gearbots.entity.custom;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.projectile.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import com.simibubi.create.AllBlocks;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class CogwheelProjectile extends AbstractHurtingProjectile implements ItemSupplier{

    private static final EntityDataAccessor<ItemStack> DATA_ITEM_STACK = SynchedEntityData.defineId(CogwheelProjectile.class, EntityDataSerializers.ITEM_STACK);

    private int projectileDamage = 1;

    public CogwheelProjectile(EntityType<? extends AbstractHurtingProjectile> entityType, Level level){
        super(entityType, level);
    }

    public CogwheelProjectile(EntityType<? extends CogwheelProjectile> entityType, double x, double y, double z, Vec3 movement, Level level) {
        super(entityType, x, y, z, movement, level);
    }

    public CogwheelProjectile(EntityType<? extends CogwheelProjectile> entityType, LivingEntity owner, Vec3 movement, Level level) {
        super(entityType, owner, movement, level);
    }




    @Override
    public ItemStack getItem() {
        return this.getEntityData().get(DATA_ITEM_STACK);
    }

    public void setItem(ItemStack stack) {
        if (stack.isEmpty()) {
            this.getEntityData().set(DATA_ITEM_STACK, this.getDefaultItem());
        } else {
            this.getEntityData().set(DATA_ITEM_STACK, stack.copyWithCount(1));
        }
    }

    private ItemStack getDefaultItem() {
        return new ItemStack(AllBlocks.COGWHEEL); //TODO: change to rendered cogwheel
    }

    @Override
    protected ParticleOptions getTrailParticle(){
        return ParticleTypes.DUST_PLUME;
    }

    @Override
    protected void onHitEntity(EntityHitResult result){
        super.onHitEntity(result);
        if (this.level() instanceof ServerLevel serverLevel){
            Entity entity1 = result.getEntity();
            Entity $$4 = this.getOwner();

            DamageSource $$6 = this.damageSources().generic();
            entity1.hurt($$6, projectileDamage);
            EnchantmentHelper.doPostAttackEffects((ServerLevel) this.level(), entity1, $$6);

        }
    }

    @Override
    protected boolean shouldBurn(){
        return false;
    }

    @Override
    public boolean hurt(DamageSource source, float amount){
        return false;
    }

    @Override
    public SlotAccess getSlot(int slot) {
        return slot == 0 ? SlotAccess.of(this::getItem, this::setItem) : super.getSlot(slot);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_ITEM_STACK, this.getDefaultItem());
    }

    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putByte("ProjectileDamage", (byte)this.projectileDamage);
    }

    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains("ProjectileDamage", 99)) {
            this.projectileDamage = compound.getByte("ProjectileDamage");
        }

    }



}
