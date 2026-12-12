package com.xmmlzwtk.ideas_create_mod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

/**
 * 无限岩浆方块：实心方块，无法用铁桶右键装岩浆。
 *
 * 无限熔岩通过方块实体暴露为标准的 Forge {@code IFluidHandler} 能力，
 * 因此机械动力动力泵以及所有兼容 Forge 流体能力的科技模组管道都能从中抽取；
 * 而普通流体方块才有的「铁桶装取」在这里并不存在。
 */
public class InfiniteLavaSourceBlock extends Block implements EntityBlock {

    public InfiniteLavaSourceBlock() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.NETHER)
                .strength(3.0F, 6.0F)
                .requiresCorrectToolForDrops()
                .sound(SoundType.METAL)
                .lightLevel(state -> 15));
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new InfiniteLavaSourceBlockEntity(pos, state);
    }
}
