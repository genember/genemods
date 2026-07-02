package net.genember.item;

import net.genember.tutorialmod.tutorialgene;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
     DeferredRegister.create(ForgeRegistries.ITEMS, tutorialgene.MOD_ID); 

     public static final RegistryObject<Item> MARIJUANA = ITEMS.register ("marijuana",
        () -> new Item(new Item.Properties()));

        public static final RegistryObject<Item> PROCESSED_MARIJUANA = ITEMS.register("processed_marijuana",
        () -> new Item(new Item.Properties()));
        
     public static void register(IEventBus eventBus)
      {
        ITEMS.register(eventBus);
     }
    }

