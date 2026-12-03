package org.firstinspires.ftc.teamcode.Util;


import java.util.function.Supplier;

public class SingleTrigger {
    private Supplier<Boolean> button;
    private boolean wasPressed;
    public SingleTrigger(Supplier<Boolean> button) {
        this.button = button;
        this.wasPressed = false;
    }

    public boolean activate() {
        if (button.get() && !wasPressed) {
            wasPressed = true;
            return true;
        } else if (!button.get()) {
            wasPressed = false;
        }
        return false;
    }
}
