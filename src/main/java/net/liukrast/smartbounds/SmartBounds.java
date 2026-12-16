package net.liukrast.smartbounds;

import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod(SmartBounds.MOD_ID)
public class SmartBounds {
    public static final String MOD_ID = "smart_bounds";

    public SmartBounds() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, SmartBoundsConfig.SPEC);
    }
}
