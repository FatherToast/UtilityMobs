package com.toast.utilitymobs.common.core.config;

import com.toast.utilitymobs.common.core.UtilityMobs;
import fathertoast.crust.api.config.common.ConfigManager;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

/**
 * Used as the sole hub for all config access from outside the config package.
 * <br><br>
 * Contains references to the main configs in this mod, which in turn provide direct 'getter' access to each
 * configurable value.
 */
public class Config {
    
    
    /**
     * Called from {@link com.toast.utilitymobs.common.core.UtilityMobs#onCommonSetup(FMLCommonSetupEvent)} to
     * enqueue config initialization on the main thread.
     */
    public static void initialize() {
        final ConfigManager cfgManager = ConfigManager.create( "UtilityMobs", UtilityMobs.MOD_ID );
        
        // TODO
    }
}
