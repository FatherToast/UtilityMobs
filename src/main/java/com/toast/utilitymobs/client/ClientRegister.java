package com.toast.utilitymobs.client;

import com.toast.utilitymobs.common.core.UtilityMobs;
import fathertoast.crust.api.config.client.ClientConfigUtil;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod.EventBusSubscriber( value = Dist.CLIENT, modid = UtilityMobs.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD )
public class ClientRegister {
    
    @SubscribeEvent
    public static void onClientSetup( FMLCommonSetupEvent event ) {
        ClientConfigUtil.registerConfigButtonAsEditScreen( ModList.get().getModContainerById( UtilityMobs.MOD_ID ).orElseThrow() );
    }
}
