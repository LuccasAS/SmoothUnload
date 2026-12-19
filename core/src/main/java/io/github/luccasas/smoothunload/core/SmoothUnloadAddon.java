package io.github.luccasas.smoothunload.core;

import net.labymod.api.addon.LabyAddon;
import net.labymod.api.models.addon.annotation.AddonMain;

@AddonMain
public class SmoothUnloadAddon extends LabyAddon<SmoothUnloadConfiguration> {

    @Override
    protected void enable() {
        registerSettingCategory();
    }

    @Override
    protected Class<SmoothUnloadConfiguration> configurationClass() {
        return SmoothUnloadConfiguration.class;
    }
}
