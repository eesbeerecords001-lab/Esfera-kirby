package com.esferakirby;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(EsferaKirbyMod.MODID)
public class EsferaKirbyMod {
    public static final String MODID = "esferakirby";

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, MODID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final RegistryObject<SoundEvent> ESFERA_KIRBY_SOUND = SOUNDS.register("esfera_kirby",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(MODID, "esfera_kirby")));

    public static final RegistryObject<Block> ESFERA_DE_PIEDRA = BLOCKS.register("esfera_de_piedra",
            () -> new EsferaBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(-1.0F, 3600000.0F)
                    .sound(SoundType.STONE)
                    .noOcclusion()));

    public static final RegistryObject<Item> ESFERA_DE_PIEDRA_ITEM = ITEMS.register("esfera_de_piedra",
            () -> new BlockItem(ESFERA_DE_PIEDRA.get(), new Item.Properties()));

    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("principal",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.esferakirby"))
                    .icon(() -> ESFERA_DE_PIEDRA_ITEM.get().getDefaultInstance())
                    .displayItems((params, output) -> output.accept(ESFERA_DE_PIEDRA_ITEM.get()))
                    .build());

    public EsferaKirbyMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        BLOCKS.register(bus);
        ITEMS.register(bus);
        SOUNDS.register(bus);
        TABS.register(bus);
    }
}
