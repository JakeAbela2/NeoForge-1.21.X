package net.jakeabela.tutorialmod.item;

import net.jakeabela.tutorialmod.TutorialMod;
import net.jakeabela.tutorialmod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.awt.*;
import java.util.function.Supplier;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TutorialMod.MOD_ID);

    public static final Supplier<CreativeModeTab> BISMUTH_ITEMS_TAB = CREATIVE_MODE_TAB.register("bismuth_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BISMUTH.get()))
            .title(Component.translatable("creativetab.tutorialmod.bismuth_items"))
            //What to display in creative tab
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(ModItems.BISMUTH);
                output.accept(ModItems.RAW_BISMUTH);
                output.accept(ModBlocks.BISMUTH_ORE);
                output.accept(ModBlocks.BISMUTH_BLOCK);
            }).build());

    public static final Supplier<CreativeModeTab> SAPPHIRE_ITEMS_TAB = CREATIVE_MODE_TAB.register("sapphire_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.SAPPHIRE.get()))
            .withTabsBefore(ResourceLocation.fromNamespaceAndPath(TutorialMod.MOD_ID, "bismuth_items_tab")) // Needed for doing more than 1 creative tab
            .title(Component.translatable("creativetab.tutorialmod.sapphire_items"))
            //What to display in creative tab
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(ModItems.SAPPHIRE);
                output.accept(ModBlocks.SAPPHIRE_ORE);
                output.accept(ModBlocks.SAPPHIRE_BLOCK);
            }).build());



    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
