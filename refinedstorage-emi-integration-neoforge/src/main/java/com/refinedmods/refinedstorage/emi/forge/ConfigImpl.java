package com.refinedmods.refinedstorage.emi.forge;

import com.refinedmods.refinedstorage.emi.common.Config;

import net.neoforged.neoforge.common.ModConfigSpec;

import static com.refinedmods.refinedstorage.emi.common.Common.MOD_ID;

public class ConfigImpl implements Config {
    private final ModConfigSpec spec;
    private final ModConfigSpec.BooleanValue exposeNetworkInventory;

    public ConfigImpl() {
        final ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        exposeNetworkInventory = builder
            .translation(translationKey("exposeNetworkInventory"))
            .comment("Expose the entire storage network inventory to EMI. "
                + "This might cause performance problems with large storage networks.")
            .define("exposeNetworkInventory", false);
        spec = builder.build();
    }

    public ModConfigSpec getSpec() {
        return spec;
    }

    @Override
    public boolean isExposeNetworkInventory() {
        return exposeNetworkInventory.get();
    }

    private static String translationKey(final String value) {
        return "text.autoconfig.%s.option.%s".formatted(MOD_ID, value);
    }
}
