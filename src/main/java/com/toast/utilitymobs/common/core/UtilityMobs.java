package com.toast.utilitymobs.common.core;

import com.mojang.logging.LogUtils;
import com.toast.utilitymobs.common.core.config.Config;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod( UtilityMobs.MOD_ID )
public class UtilityMobs {
    
    /** The mod's ID. */
    public static final String MOD_ID = "utilitymobs";
    /** A logger instance named after this mod class. */
    private static final Logger LOGGER = LogUtils.getLogger();
    
    
    public UtilityMobs( FMLJavaModLoadingContext context ) {
        IEventBus modEventBus = context.getModEventBus();
        
        modEventBus.addListener( this::onCommonSetup );
    }
    
    private void onCommonSetup( final FMLCommonSetupEvent event ) {
        event.enqueueWork( Config::initialize );
    }
    
    /** @return A resource location under this mod's namespace with the specified path. */
    public static ResourceLocation rl( String path ) {
        return ResourceLocation.fromNamespaceAndPath( MOD_ID, path );
    }
}
