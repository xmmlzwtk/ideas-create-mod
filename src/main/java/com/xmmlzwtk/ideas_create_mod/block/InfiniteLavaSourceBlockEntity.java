package com.xmmlzwtk.ideas_create_mod.block;

import com.xmmlzwtk.ideas_create_mod.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler.FluidAction;

/**
 * 无限岩浆方块的方块实体：向任意方向暴露无限熔岩的流体能力。
 */
public class InfiniteLavaSourceBlockEntity extends BlockEntity {

    private final InfiniteLavaFluidHandler fluidHandler = new InfiniteLavaFluidHandler();
    private final LazyOptional<IFluidHandler> fluidHandlerCapability = LazyOptional.of(() -> fluidHandler);

    public InfiniteLavaSourceBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.INFINITE_LAVA_SOURCE.get(), pos, state);
    }

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> capability, Direction side) {
        if (capability == ForgeCapabilities.FLUID_HANDLER) {
            return fluidHandlerCapability.cast();
        }
        return super.getCapability(capability, side);
    }

    @Override
    public void invalidateCaps() {
        super.invalidateCaps();
        fluidHandlerCapability.invalidate();
    }

    /**
     * 无限熔岩流体处理器：永远是满的，抽取不减少，不接受填充。
     *
     * 语义对齐机械动力的创造流体罐（CreativeSmartFluidTank）：
     * {@code drain} 始终返回所请求的数量但从不扣减存量，因此等效于无限；
     * {@code fill} 一律拒绝，避免被当作可注入的容器。
     */
    private static final class InfiniteLavaFluidHandler implements IFluidHandler {

        private static final FluidStack INFINITE_LAVA = new FluidStack(Fluids.LAVA, Integer.MAX_VALUE);

        @Override
        public int getTanks() {
            return 1;
        }

        @Override
        public FluidStack getFluidInTank(int tank) {
            return INFINITE_LAVA.copy();
        }

        @Override
        public int getTankCapacity(int tank) {
            return Integer.MAX_VALUE;
        }

        @Override
        public boolean isFluidValid(int tank, FluidStack stack) {
            return stack.getFluid() == Fluids.LAVA;
        }

        @Override
        public int fill(FluidStack resource, FluidAction action) {
            return 0;
        }

        @Override
        public FluidStack drain(FluidStack resource, FluidAction action) {
            if (resource.isEmpty() || resource.getFluid() != Fluids.LAVA) {
                return FluidStack.EMPTY;
            }
            return new FluidStack(Fluids.LAVA, resource.getAmount());
        }

        @Override
        public FluidStack drain(int maxDrain, FluidAction action) {
            if (maxDrain <= 0) {
                return FluidStack.EMPTY;
            }
            return new FluidStack(Fluids.LAVA, maxDrain);
        }
    }
}
