package com.refinedmods.refinedstorage.emi.fabric;

import com.refinedmods.refinedstorage.emi.common.Common;
import com.refinedmods.refinedstorage.emi.common.Config;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigData;

@me.shedaniel.autoconfig.annotation.Config(name = Common.MOD_ID)
@SuppressWarnings({"FieldCanBeLocal", "FieldMayBeFinal", "CanBeFinal"})
public class ConfigImpl implements ConfigData, Config {
    private boolean exposeNetworkInventory = false;

    public static ConfigImpl get() {
        return AutoConfig.getConfigHolder(ConfigImpl.class).getConfig();
    }

    @Override
    public boolean isExposeNetworkInventory() {
        return exposeNetworkInventory;
    }
}
