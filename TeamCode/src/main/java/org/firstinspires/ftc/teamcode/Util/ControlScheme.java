package org.firstinspires.ftc.teamcode.Util;

import com.qualcomm.robotcore.hardware.Gamepad;
import java.util.function.Supplier;

public class ControlScheme {
    public static Supplier<Float> DRIVE_STRAFE;
    public static Supplier<Float> DRIVE_FB;
    public static Supplier<Float> DRIVE_ROTATE;
    public static Supplier<Boolean> DRIVE_SLOW_MODE;

    public static Supplier<Boolean> SHOOT_TURRET_FULL;
    public static Supplier<Boolean> SHOOT_TURRET_HALF;
    public static Supplier<Boolean> SHOOT_TURRET_STOP;
    public static Supplier<Double> SPIN_TURRET_X;
    public static Supplier<Double> SPIN_TURRET_Y;

    public static Supplier<Double> INTAKE;
    public static Supplier<Double> OUTTAKE;
    public static Supplier<Double> TRANSFER;
    public static Supplier<Double> TRANSFER_REVERSE;

    public static Supplier<Boolean> TURRET_HOOD_LOW;
    public static Supplier<Boolean> TURRET_HOOD_HALF;
    public static Supplier<Boolean> TURRET_HOOD_HIGH;

    public static Supplier<Boolean> VISION_TOGGLE;


    public static void initDriver(Gamepad gamepad1) {
        DRIVE_STRAFE = () -> gamepad1.left_stick_x;
        DRIVE_FB = () -> gamepad1.left_stick_y;
        DRIVE_ROTATE = () -> gamepad1.right_stick_x;
        DRIVE_SLOW_MODE = () -> gamepad1.b;

        INTAKE = () -> (double) gamepad1.right_trigger;
        OUTTAKE = () -> (double) gamepad1.left_trigger;
    }

    public static void initOperator(Gamepad gamepad2) {
        SHOOT_TURRET_FULL  = () -> gamepad2.dpad_up;
        SHOOT_TURRET_HALF  = gamepad2::dpadRightWasPressed                                                                                                                                                                                                                                   ;
        SHOOT_TURRET_STOP  = () -> gamepad2.dpad_down;
        SPIN_TURRET_X = () -> (double) gamepad2.right_stick_x;
        SPIN_TURRET_Y = () -> (double) gamepad2.right_stick_y;
        TRANSFER = () -> (double) gamepad2.right_trigger;
        TRANSFER_REVERSE = () -> (double) gamepad2.left_trigger;
        TURRET_HOOD_LOW = () -> gamepad2.b;
        TURRET_HOOD_HALF = () -> gamepad2.a;
        TURRET_HOOD_HIGH = () -> gamepad2.x;

        VISION_TOGGLE = gamepad2::rightBumperWasPressed;
    }

}
