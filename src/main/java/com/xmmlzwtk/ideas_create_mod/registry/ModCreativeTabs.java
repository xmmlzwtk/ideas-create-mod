package com.xmmlzwtk.ideas_create_mod.registry;

import com.simibubi.create.AllItems;
import com.xmmlzwtk.ideas_create_mod.IdeasCreateMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/**
 * 创造模式物品栏标签页。
 *
 * 只收录可直接获取的材料与成品。序列装配的三个半成品（incomplete_blaze_burner /
 * incomplete_creation_core / incomplete_kinetic_mechanism）一律不放进创造栏：
 * 它们只能由序列装配产线产出，放出来会让玩家误以为是可独立合成的物品。
 */
public class ModCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, IdeasCreateMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + IdeasCreateMod.MOD_ID))
                    // 图标：Create 扳手
                    .icon(() -> AllItems.WRENCH.asStack())
                    .displayItems((parameters, output) -> {
                        // 本模组材料与成品（半成品不收录，见类注释）
                        output.accept(ModItems.COMPACTED_NETHERRACK.get());
                        output.accept(ModItems.CRUSHED_NETHERRACK.get());
                        output.accept(ModItems.CREATION_CORE.get());
                        output.accept(ModItems.KINETIC_MECHANISM.get());
                        output.accept(ModItems.INFINITE_LAVA_SOURCE.get());
                        // TODO: 新增物品/方块后，把它们加进这里
                        // output.accept(ModItems.MY_ITEM.get());
                        // output.accept(ModBlocks.MY_BLOCK.get());
                    })
                    .build());

    public static void register(IEventBus modEventBus) {
        TABS.register(modEventBus);
    }
}
