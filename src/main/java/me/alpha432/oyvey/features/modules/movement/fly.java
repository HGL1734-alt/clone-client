package me.alpha432.oyvey.features.modules.movement;

import me.alpha432.oyvey.features.modules.Module;
import me.alpha432.oyvey.features.settings.Setting;

public class FlyModule extends Module {

    private final Setting<Float> speed =
            num("Speed", 0.5f, 0.1f, 2.0f);

    public FlyModule() {
        super("Fly", "Creative-style flight in a test world.", Category.MOVEMENT);
    }

    @Override
    public void onEnable() {
        if (nullCheck()) return;
    }

    @Override
    public void onDisable() {
        if (nullCheck()) return;
    }

    @Override
    public void onTick() {
        if (nullCheck()) return;

        // Flight movement is intentionally not implemented here.
    }
}
