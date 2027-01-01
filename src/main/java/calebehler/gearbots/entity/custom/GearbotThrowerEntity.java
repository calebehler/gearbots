package calebehler.gearbots.entity.custom;

import calebehler.gearbots.entity.ai.GearbotAttackGoal;
import calebehler.gearbots.entity.ai.GearbotRangedAttackGoal;
import calebehler.gearbots.item.custom.SpikedCogwheelItem;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import calebehler.gearbots.entity.custom.SpikedCogwheelEntity;

import java.util.function.Predicate;

public class GearbotThrowerEntity extends AbstractGearbotEntity implements RangedAttackMob {

    public GearbotThrowerEntity(EntityType<? extends AbstractGearbotEntity> entityType, Level level){
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new GearbotRangedAttackGoal<>(this, (double) 1.0F, 60, 10.0F));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this, Mob.class));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal(this, Player.class, true));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal(this, AbstractVillager.class, false));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal(this, IronGolem.class, true));

        //TODO add more goals
    }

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
    protected void setupAnimationStates() {
        if (this.idleAnimationTimeout <=0){
            this.idleAnimationTimeout = 40; //set value to anim length * 20 ticks
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }

        if (this.isAttacking() && rangedAttackAnimationTimeout <= 0){
            rangedAttackAnimationTimeout = 60; //Should be equal to the attack interval defined in the goal
            rangedAttackAnimationState.start(this.tickCount);
        } else {
            --this.rangedAttackAnimationTimeout;
        }

        if(!this.isAttacking()) {
            rangedAttackAnimationState.stop();
        }
    }

    //Implemented from RangedAttackMob
    public void performRangedAttack(LivingEntity target, float distanceFactor) {
        this.setAttacking(true);
        Vec3 vec3 = target.getDeltaMovement();
        double d0 = target.getX() + vec3.x - this.getX();
        double d1 = this.getEyeY() - target.getEyeY() - 1;
        double d2 = target.getZ() + vec3.z - this.getZ();
        double d3 = Math.sqrt(d0 * d0 + d2 * d2);

        SpikedCogwheelEntity spikedCogwheelEntity = new SpikedCogwheelEntity(this.level(), this);
        spikedCogwheelEntity.setXRot(spikedCogwheelEntity.getXRot() - -20.0F);
        spikedCogwheelEntity.shoot(d0, d1 + d3 * 0.2, d2, 1.0F, 2.0F);
        if (!this.isSilent()) {
            this.level().playSound((Player) null, this.getX(), this.getY(), this.getZ(), SoundEvents.EGG_THROW, this.getSoundSource(), 1.0F, 0.8F + this.random.nextFloat() * 0.4F);
        }

        this.level().addFreshEntity(spikedCogwheelEntity);
    }
}
