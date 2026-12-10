package org.firstinspires.ftc.teamcode.Util;

public class IDs {
    public interface Drivetrain {
        String FRONT_LEFT_MOTOR_ID = "2";
        String FRONT_RIGHT_MOTOR_ID = "1";
        String BACK_LEFT_MOTOR_ID = "3";
        String BACK_RIGHT_MOTOR_ID = "0";
    }

    public interface Turret {
        String TURRET_SPIN_MOTOR_ID = "Turret Spin";
        String TURRET_SHOOT_MOTOR_ID = "Turret Shoot";
        String HOOD_SERVO_ID = "Hood Servo";
        String LED_ID = "LED";
    }

    public interface Intake {
        String INTAKE1_MOTOR_ID = "Intake1";
        String INTAKE2_MOTOR_ID = "Intake2";
    }

    public interface Vision {
        public static final String CAM_ID = "Webcam 1";
    }

    public static final String CONTROL_HUB_IMU = "IMU";
    public static final String CONTROL_HUB = "Control hub";

}
