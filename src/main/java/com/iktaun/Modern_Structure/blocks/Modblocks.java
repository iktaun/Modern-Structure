package com.iktaun.Modern_Structure.blocks;

import com.iktaun.Modern_Structure.blocks.custom.AllBitumenBlock;
import com.iktaun.Modern_Structure.items.Moditems;
import com.iktaun.Modern_Structure.mapcolor.custom.CustomColorAdapter;
import com.iktaun.Modern_Structure.mapcolor.custom.ModernColors;
import com.iktaun.Modern_Structure.modernstructure;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class Modblocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, modernstructure.MOD_ID);

    public static final RegistryObject<Block> BITUMEN_BLOCK =
            registerBlock("bitumen_block", () ->
                    new Block(BlockBehaviour.Properties.of()
                            .mapColor(CustomColorAdapter.toMinecraftMapColor(ModernColors.ASPHALT_BLACK))
                            .strength(0.25F)));
    public static final RegistryObject<Block> WHITE_STRAIGHT_SIGNAL_BITUMEN_BLOCK =
            registerBlock("white_straight_signal_bitumen_block", () ->
                    new AllBitumenBlock(BlockBehaviour.Properties.of()
                            .mapColor(CustomColorAdapter.toMinecraftMapColor(ModernColors.ROAD_MARKING_WHITE))
                            .strength(0.25F)));
    public static final RegistryObject<Block> YELLOW_STRAIGHT_SIGNAL_BITUMEN_BLOCK =
            registerBlock("yellow_straight_signal_bitumen_block", () ->
                    new AllBitumenBlock(BlockBehaviour.Properties.of()
                            .mapColor(CustomColorAdapter.toMinecraftMapColor(ModernColors.ROAD_MARKING_YELLOW))
                            .strength(0.25F)));
    public static final RegistryObject<Block> WHITE_DOUBLE_STRAIGHT_SIGNAL_BITUMEN_BLOCK =
            registerBlock("white_double_straight_signal_bitumen_block", () ->
                    new AllBitumenBlock(BlockBehaviour.Properties.of()
                            .mapColor(CustomColorAdapter.toMinecraftMapColor(ModernColors.ROAD_MARKING_WHITE))
                            .strength(0.25F)));
    public static final RegistryObject<Block> YELLOW_DOUBLE_STRAIGHT_SIGNAL_BITUMEN_BLOCK =
            registerBlock("yellow_double_straight_signal_bitumen_block", () ->
                    new AllBitumenBlock(BlockBehaviour.Properties.of()
                            .mapColor(CustomColorAdapter.toMinecraftMapColor(ModernColors.ROAD_MARKING_YELLOW))
                            .strength(0.25F)));
    public static final RegistryObject<Block> WHITE_CORNER_SIGNAL_BITUMEN_BLOCK =
            registerBlock("white_corner_signal_bitumen_block", () ->
                    new AllBitumenBlock(BlockBehaviour.Properties.of()
                            .mapColor(CustomColorAdapter.toMinecraftMapColor(ModernColors.ROAD_MARKING_WHITE))
                            .strength(0.25F)));
    public static final RegistryObject<Block> YELLOW_CORNER_SIGNAL_BITUMEN_BLOCK =
            registerBlock("yellow_corner_signal_bitumen_block", () ->
                    new AllBitumenBlock(BlockBehaviour.Properties.of()
                            .mapColor(CustomColorAdapter.toMinecraftMapColor(ModernColors.ROAD_MARKING_YELLOW))
                            .strength(0.25F)));
    public static final RegistryObject<Block> WHITE_T_SHAPED_SIGNAL_BITUMEN_BLOCK =
            registerBlock("white_t_shaped_signal_bitumen_block", () ->
                    new AllBitumenBlock(BlockBehaviour.Properties.of()
                            .mapColor(CustomColorAdapter.toMinecraftMapColor(ModernColors.ROAD_MARKING_WHITE))
                            .strength(0.25F)));
    public static final RegistryObject<Block> YELLOW_T_SHAPED_SIGNAL_BITUMEN_BLOCK =
            registerBlock("yellow_t_shaped_signal_bitumen_block", () ->
                    new AllBitumenBlock(BlockBehaviour.Properties.of()
                            .mapColor(CustomColorAdapter.toMinecraftMapColor(ModernColors.ROAD_MARKING_YELLOW))
                            .strength(0.25F)));
    public static final RegistryObject<Block> WHITE_CROSS_SIGNAL_BITUMEN_BLOCK =
            registerBlock("white_cross_signal_bitumen_block", () ->
                    new AllBitumenBlock(BlockBehaviour.Properties.of()
                            .mapColor(CustomColorAdapter.toMinecraftMapColor(ModernColors.ROAD_MARKING_WHITE))
                            .strength(0.25F)));
    public static final RegistryObject<Block> YELLOW_CROSS_SIGNAL_BITUMEN_BLOCK =
            registerBlock("yellow_cross_signal_bitumen_block", () ->
                    new AllBitumenBlock(BlockBehaviour.Properties.of()
                            .mapColor(CustomColorAdapter.toMinecraftMapColor(ModernColors.ROAD_MARKING_WHITE))
                            .strength(0.25F)));


    private static <T extends Block> void registerBlockItems(String name, RegistryObject<T> block) {
        Moditems.ITEMS.register(name,() -> new BlockItem(
                block.get(),
                new Item.Properties()));
    }

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> blocks = BLOCKS.register(name,block);
        registerBlockItems(name,blocks);
        return blocks;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}

