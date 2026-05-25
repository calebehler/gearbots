package calebehler.gearbots.entity.custom;

import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class GearbotSlammerEntity extends Monster {

    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    public GearbotSlammerEntity(EntityType<? extends Monster> entityType, Level level){
        super(entityType, level);
    }

    @Override
    protected void registerGoals(){
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 6.0f));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createLivingAttributes()
            .add(Attributes.MAX_HEALTH, 10d)
            .add(Attributes.MOVEMENT_SPEED, 0.5d);
    }

    private void setupAnimationStates() {
        if (this.idleAnimationTimeout <=0 ){
            this.idleAnimationTimeout = 40; //TODO change to new value
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    @Override
    public void tick(){
        super.tick();
        if (this.level().isClientSide()) {
            this.setupAnimationStates();
        }
    }

}
