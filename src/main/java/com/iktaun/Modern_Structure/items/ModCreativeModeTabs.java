package com.iktaun.Modern_Structure.items;

import com.iktaun.Modern_Structure.blocks.Modblocks;
import com.iktaun.Modern_Structure.modernstructure;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, modernstructure.MOD_ID);

    public static final RegistryObject<CreativeModeTab> ROAD_BLOCKS_TAB =
            CREATIVE_MODE_TABS.register("road_blocks_tab",() -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Modblocks.BITUMEN_BLOCK.get()))
                    .title(Component.translatable("itemGroup.road_blocks"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(Modblocks.BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.WHITE_STRAIGHT_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.YELLOW_STRAIGHT_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.YELLOW_DOUBLE_STRAIGHT_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.WHITE_DOUBLE_STRAIGHT_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.WHITE_CORNER_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.YELLOW_CORNER_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.YELLOW_T_SHAPED_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.WHITE_T_SHAPED_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.WHITE_CROSS_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.YELLOW_CROSS_SIGNAL_BITUMEN_BLOCK.get());
                    }).build());
    public static final RegistryObject<CreativeModeTab> SIGNAL_NOTE_TAB =
            CREATIVE_MODE_TABS.register("signal_note_tab",() -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Modblocks.WHITE_STRAIGHT_SIGNAL_BITUMEN_BLOCK.get()))
                    .title(Component.translatable("itemGroup.signal_note"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(Modblocks.WHITE_STRAIGHT_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.YELLOW_STRAIGHT_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.YELLOW_DOUBLE_STRAIGHT_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.WHITE_DOUBLE_STRAIGHT_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.WHITE_CORNER_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.YELLOW_CORNER_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.YELLOW_T_SHAPED_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.WHITE_T_SHAPED_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.WHITE_CROSS_SIGNAL_BITUMEN_BLOCK.get());
                        pOutput.accept(Modblocks.YELLOW_CROSS_SIGNAL_BITUMEN_BLOCK.get());
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
