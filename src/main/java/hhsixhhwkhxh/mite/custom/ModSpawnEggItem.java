package hhsixhhwkhxh.mite.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.Spawner;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.function.Consumer;

public class ModSpawnEggItem<T extends Mob> extends SpawnEggItem {

    private final EntityType<T> defaultType;
    private final Consumer<T> entityPropertySetter;

    public ModSpawnEggItem(EntityType<T> defaultType, Consumer<T> entityPropertySetter, Properties properties) {
        super(defaultType, properties);
        this.entityPropertySetter = entityPropertySetter;
        this.defaultType = defaultType;
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        } else {
            ItemStack itemstack = context.getItemInHand();
            BlockPos clickedPos = context.getClickedPos();
            Direction direction = context.getClickedFace();
            BlockState blockstate = level.getBlockState(clickedPos);
            if (level.getBlockEntity(clickedPos) instanceof Spawner spawner) {
                spawner.setEntityId(defaultType, level.getRandom());
                level.sendBlockUpdated(clickedPos, blockstate, blockstate, 3);
                level.gameEvent(context.getPlayer(), GameEvent.BLOCK_CHANGE, clickedPos);
                itemstack.shrink(1);
                return InteractionResult.SUCCESS;
            } else {
                BlockPos spawnPos;
                if (blockstate.getCollisionShape(level, clickedPos).isEmpty()) {
                    spawnPos = clickedPos;
                } else {
                    spawnPos = clickedPos.relative(direction);
                }

                T entity = defaultType.spawn(
                        (ServerLevel)level,
                        itemstack,
                        context.getPlayer(),
                        spawnPos,
                        EntitySpawnReason.SPAWN_ITEM_USE,
                        true,
                        !Objects.equals(clickedPos, spawnPos) && direction == Direction.UP
                );
                if (entity != null) {
                    entityPropertySetter.accept(entity);
                    itemstack.shrink(1);
                    level.gameEvent(context.getPlayer(), GameEvent.ENTITY_PLACE, clickedPos);
                }

                return InteractionResult.SUCCESS;
            }
        }
    }


    @Override
    public @NotNull InteractionResult use(@NotNull Level level, Player player, @NotNull InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        BlockHitResult blockhitresult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if (blockhitresult.getType() != HitResult.Type.BLOCK) {
            return InteractionResult.PASS;
        } else if (level instanceof ServerLevel serverlevel) {
            BlockPos pos = blockhitresult.getBlockPos();
            if (!(level.getBlockState(pos).getBlock() instanceof LiquidBlock)) {
                return InteractionResult.PASS;
            } else if (level.mayInteract(player, pos) && player.mayUseItemAt(pos, blockhitresult.getDirection(), itemstack)) {

                T entity = defaultType.spawn(serverlevel, itemstack, player, pos, EntitySpawnReason.SPAWN_ITEM_USE, false, false);
                if (entity == null) {
                    return InteractionResult.PASS;
                } else {
                    entityPropertySetter.accept(entity);
                    itemstack.consume(1, player);
                    player.awardStat(Stats.ITEM_USED.get(this));
                    level.gameEvent(player, GameEvent.ENTITY_PLACE, entity.position());
                    return InteractionResult.SUCCESS;
                }
            } else {
                return InteractionResult.FAIL;
            }
        } else {
            return InteractionResult.SUCCESS;
        }
    }
}
