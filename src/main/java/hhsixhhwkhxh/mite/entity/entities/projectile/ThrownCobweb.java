package hhsixhhwkhxh.mite.entity.entities.projectile;

import hhsixhhwkhxh.mite.entity.entities.monster.spider.AbstractSpider;
import hhsixhhwkhxh.mite.entity.ModEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;

public class ThrownCobweb extends ThrowableItemProjectile {
    private static final EntityDimensions ZERO_SIZED_DIMENSIONS = EntityDimensions.fixed(0.0F, 0.0F);

    private boolean hasPlaceWeb = false;

    public ThrownCobweb(EntityType<? extends ThrownCobweb> entityType, Level level) {
        super(entityType, level);
    }

    public ThrownCobweb(Level level, LivingEntity owner, ItemStack item) {
        super(ModEntityTypes.COBWEB.get(), owner, level, item);
    }

    public ThrownCobweb(Level level, double x, double y, double z, ItemStack item) {
        super(ModEntityTypes.COBWEB.get(), x, y, z, level, item);
    }

    /**
     * Handles an entity event received from a {@link net.minecraft.network.protocol.game.ClientboundEntityEventPacket}.
     */
    @Override
    public void handleEntityEvent(byte id) {
        if (id == 3) {
            double d0 = 0.08;

            for (int i = 0; i < 8; i++) {
                this.level()
                    .addParticle(
                        new ItemParticleOption(ParticleTypes.ITEM, this.getItem()),
                        this.getX(),
                        this.getY(),
                        this.getZ(),
                        (this.random.nextFloat() - 0.5) * 0.08,
                        (this.random.nextFloat() - 0.5) * 0.08,
                        (this.random.nextFloat() - 0.5) * 0.08
                    );
            }
        }
    }

    /**
     * Called when the arrow hits an entity
     */
    @Override
    protected void onHitEntity(@NotNull EntityHitResult result) {
        super.onHitEntity(result);

        Entity entity = result.getEntity();
        if (isOnFire()){
            entity.setRemainingFireTicks(entity.getRemainingFireTicks() + 100);
        }

        tryPlaceWeb(BlockPos.containing(entity.position()));

        result.getEntity().hurt(this.damageSources().thrown(this, this.getOwner()), 1.0F);

        discard();
    }

    /**
     * Called when this EntityFireball hits a block or entity.
     */
    @Override
    protected void onHit(@NotNull HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {


            tryPlaceWeb(BlockPos.containing(result.getLocation()));
            this.discard();
        }
    }

    @Override
    protected boolean canHitEntity(@NotNull Entity target) {
        return (super.canHitEntity(target) && !(target instanceof AbstractSpider));
    }

    @Override
    protected @NotNull Item getDefaultItem() {
        return Items.COBWEB;
    }

    private void tryPlaceWeb(BlockPos blockPos){

        if(hasPlaceWeb){
            return;
        }

        if(canPlaceWeb(blockPos)){
            level().setBlockAndUpdate(blockPos, Blocks.COBWEB.defaultBlockState());
            hasPlaceWeb = true;
        }
        if(isOnFire()){
            for (int index = 0; index < 4; index++) {
                Direction direction = Direction.from2DDataValue(index);
                var surroundPos = blockPos.relative(direction);

                if(canPlaceWeb(surroundPos)){
                    level().setBlockAndUpdate(surroundPos, Blocks.FIRE.defaultBlockState());
                }

            }
        }


    }

    protected boolean canPlaceWeb(BlockPos blockPos){
        var blockState = level().getBlockState(blockPos);
        return blockState.isAir() || blockState.is(Blocks.POWDER_SNOW);
    }
}
