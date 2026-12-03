package org.firstinspires.ftc.teamcode.Util;


import java.util.function.Supplier;

public class Toggle {
    private Supplier<Boolean> button;
    private boolean wasPressed;
    private boolean mode;
    public Toggle(Supplier<Boolean> button) {
        this.button = button;
        this.wasPressed = false;
    }

    public boolean activate() {
        if (button.get() && !wasPressed) {
            mode = !mode;
        } else if (!button.get()) {
            wasPressed = false;
        }
        return mode;
    }
}
