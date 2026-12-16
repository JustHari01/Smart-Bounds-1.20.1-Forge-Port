package net.liukrast.smartbounds;

import net.minecraftforge.common.ForgeConfigSpec;

public class SmartBoundsConfig {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    static {
        BUILDER.comment("Each option enables the smaller render bounds of one Create block.",
                "Turn one off if something from that block disappears while still on screen. Changes apply to blocks loaded afterwards.");
    }

    public static final ForgeConfigSpec.BooleanValue MECHANICAL_ARMS = option("mechanicalArms");
    public static final ForgeConfigSpec.BooleanValue BELTS = option("belts");
    public static final ForgeConfigSpec.BooleanValue CHAIN_CONVEYORS = option("chainConveyors");
    public static final ForgeConfigSpec.BooleanValue FACTORY_PANELS = option("factoryPanels");
    public static final ForgeConfigSpec.BooleanValue FROGPORTS = option("frogports");
    public static final ForgeConfigSpec.BooleanValue PSI_AND_DEPLOYERS = option("psiAndDeployers");
    public static final ForgeConfigSpec.BooleanValue ROLLERS = option("rollers");
    public static final ForgeConfigSpec.BooleanValue EJECTORS = option("ejectors");
    public static final ForgeConfigSpec.BooleanValue TRACKS = option("tracks");
    public static final ForgeConfigSpec.BooleanValue SCHEMATICANNONS = option("schematicannons");

    public static final ForgeConfigSpec SPEC = BUILDER.build();

    private static ForgeConfigSpec.BooleanValue option(String name) {
        return BUILDER.define(name, true);
    }

    public static boolean enabled(ForgeConfigSpec.BooleanValue option) {
        return !SPEC.isLoaded() || option.get();
    }
}
