package calebehler.gearbots.item.custom;

import calebehler.gearbots.entity.custom.SpikedCogwheelEntity;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class SpikedCogwheelItem extends Item implements ProjectileItem {


    public SpikedCogwheelItem(Item.Properties properties) {
        super(properties);
    }

    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        level.playSound((Player) null, player.getX(), player.getY(), player.getZ(), SoundEvents.EGG_THROW, SoundSource.PLAYERS, 0.5F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));

        if (!level.isClientSide) {
            SpikedCogwheelEntity spikedCogwheelEntity = new SpikedCogwheelEntity(level, player);
            spikedCogwheelEntity.setItem(itemstack);
            spikedCogwheelEntity.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 1.0F);
            level.addFreshEntity(spikedCogwheelEntity);
        }
        player.awardStat(Stats.ITEM_USED.get(this));
        itemstack.consume(1, player);
        return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
    }



    @Override
    public Projectile asProjectile(Level level, Position pos, ItemStack stack, Direction direction) {
        SpikedCogwheelEntity projectile = new SpikedCogwheelEntity(level, pos.x(), pos.y(), pos.z());
        projectile.setItem(stack);

        return projectile;
    }



}
