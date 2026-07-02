package net.genember.item;

import net.genember.tutorialmod.tutorialgene;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTAbs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
     DeferredRegister.create(Registries.CREATIVE_MODE_TAB, tutorialgene.MOD_ID);


     public static final RegistryObject<CreativeModeTab> TUTORIAL_TAB = CREATIVE_MODE_TABS.register("tutorial_tab",
     () -> CreativeModeTab.builder().icon(() -> new ItemStack (ModItems.MARIJUANA.get()))
     .title(Component.translatable("maricosas"))
     .displayItems((pParameters, p0utput) ->{
         p0utput.accept(ModItems.MARIJUANA.get());
         p0utput.accept(ModItems.PROCESSED_MARIJUANA.get());
         p0utput.accept(Items.DIAMOND);
    })
    .build());

     public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
     }

}
