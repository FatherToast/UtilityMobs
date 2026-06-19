package com.toast.utilitymobs.common.core;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod( UtilityMobs.MODID )
public class UtilityMobs {
    
    public static final String MODID = "utilitymobs";
    private static final Logger LOGGER = LogUtils.getLogger();
    
    
    public UtilityMobs( FMLJavaModLoadingContext context ) {
        IEventBus modEventBus = context.getModEventBus();
        
        modEventBus.addListener( this::commonSetup );
    }
    
    private void commonSetup( final FMLCommonSetupEvent event ) {
    
    }
    
    public static ResourceLocation resLoc( String path ) {
        return ResourceLocation.fromNamespaceAndPath( MODID, path );
    }
}
