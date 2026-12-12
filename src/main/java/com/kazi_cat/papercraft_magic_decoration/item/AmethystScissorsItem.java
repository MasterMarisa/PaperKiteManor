package com.kazi_cat.papercraft_magic_decoration.item;

import com.kazi_cat.papercraft_magic_decoration.init.ModRecipes;
import com.kazi_cat.papercraft_magic_decoration.utils.ItemUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.minecraft.world.item.crafting.SingleRecipeInput;


public class AmethystScissorsItem extends ShearsItem {
    public AmethystScissorsItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);

        if (level.isClientSide) {
            boolean handled = state.is(Blocks.BUDDING_AMETHYST) || level.getRecipeManager()
                    .getRecipeFor(ModRecipes.PAPERMAKING_RECIPE, new SingleRecipeInput(new ItemStack(state.getBlock().asItem())), level)
                    .isPresent();
            return handled ? InteractionResult.SUCCESS : super.useOn(context);
        }

        if (state.is(Blocks.BUDDING_AMETHYST)) {
            Player player = context.getPlayer();
            if (player != null && !player.isCreative()) {
                context.getItemInHand().hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
            }
            level.playSound(context.getPlayer(), pos, SoundEvents.SNOW_GOLEM_SHEAR, SoundSource.PLAYERS);
            level.destroyBlock(pos, false, context.getPlayer(), Block.UPDATE_ALL);
            ItemUtils.spawnItemEntity(level, pos.getCenter(), new ItemStack(Items.BUDDING_AMETHYST));
            return InteractionResult.SUCCESS;
        }

        return level.getRecipeManager().getRecipeFor(ModRecipes.PAPERMAKING_RECIPE, new SingleRecipeInput(new ItemStack(state.getBlock().asItem())), level)
                .map(recipe -> {
                    Player player = context.getPlayer();
                    if (player != null && !player.isCreative()) {
                        context.getItemInHand().hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
                    }
                    level.playSound(context.getPlayer(), pos, SoundEvents.SNOW_GOLEM_SHEAR, SoundSource.PLAYERS);
                    level.destroyBlock(pos, false, context.getPlayer(), Block.UPDATE_ALL);
                    ItemUtils.spawnItemEntity(level, pos.getCenter(), recipe.value().getResult().copy());
                    return InteractionResult.SUCCESS;
                }).orElse(super.useOn(context));
    }

    @Override
    public UseAnim getUseAnimation(ItemStack itemstack) {
        return UseAnim.BLOCK;
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public boolean isFoil(ItemStack itemstack) {
        return true;
    }
}
