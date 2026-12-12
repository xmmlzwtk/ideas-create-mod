package com.xmmlzwtk.ideas_create_mod.registry;

import com.xmmlzwtk.ideas_create_mod.IdeasCreateMod;
import com.xmmlzwtk.ideas_create_mod.block.InfiniteLavaSourceBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * 方块实体注册表。
 */
public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, IdeasCreateMod.MOD_ID);

    public static final RegistryObject<BlockEntityType<InfiniteLavaSourceBlockEntity>> INFINITE_LAVA_SOURCE =
            BLOCK_ENTITIES.register("infinite_lava_source",
                    () -> BlockEntityType.Builder.of(
                                    InfiniteLavaSourceBlockEntity::new,
                                    ModBlocks.INFINITE_LAVA_SOURCE.get())
                            .build(null));

    public static void register(IEventBus modEventBus) {
        BLOCK_ENTITIES.register(modEventBus);
    }
}
