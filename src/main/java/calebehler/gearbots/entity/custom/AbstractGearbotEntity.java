package calebehler.gearbots.entity.custom;

import calebehler.gearbots.entity.ModEntities;
import calebehler.gearbots.entity.ai.GearbotAttackGoal;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import com.simibubi.create.content.equipment.wrench.WrenchItem;


public abstract class AbstractGearbotEntity extends Monster {
    //TODO: add animationStates & timeouts for each animation
    public final AnimationState idleAnimationState = new AnimationState();
    protected int idleAnimationTimeout = 0;

    //Boolean that automatically syncs between client and server upon changing
    protected static final EntityDataAccessor<Boolean> ATTACKING = SynchedEntityData.defineId(AbstractGearbotEntity.class, EntityDataSerializers.BOOLEAN);

    public final AnimationState attackAnimationState = new AnimationState();
    public final AnimationState rangedAttackAnimationState = new AnimationState();
    public int attackAnimationTimeout = 0;
    public int rangedAttackAnimationTimeout = 0;

    public AbstractGearbotEntity(EntityType<? extends Monster> entityType, Level level){
        super(entityType, level);
    }

    @Override
    protected abstract void registerGoals();

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 10d)
                .add(Attributes.MOVEMENT_SPEED, 0.25d)
                .add(Attributes.FOLLOW_RANGE, 30d)
                .add(Attributes.ENTITY_INTERACTION_RANGE, 5d);
        //.add(Attributes.ARMOR, 4d)
        //.add(Attributes.ARMOR_TOUGHNESS, 1d);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ATTACKING, false);
    }

    public void setAttacking(boolean attacking){
        this.entityData.set(ATTACKING, attacking);
    }
    public boolean isAttacking(){
        return this.entityData.get(ATTACKING);
    }

    @Override
    public boolean isWithinMeleeAttackRange(LivingEntity entity) {
        return super.isWithinMeleeAttackRange(entity);
    }

    protected abstract void setupAnimationStates();

    @Override
    public void tick(){
        super.tick();
        if (this.level().isClientSide()) {
            this.setupAnimationStates();

        }
    }

    //TODO: populateDefaultEquipmentSlots

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if(source.getWeaponItem() != null && source.getWeaponItem().getItem() instanceof WrenchItem){
            amount *= 2f;
        }
        return super.hurt(source, amount);
    }
}
