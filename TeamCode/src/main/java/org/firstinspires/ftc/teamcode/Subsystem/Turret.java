package org.firstinspires.ftc.teamcode.Subsystem;

import static org.firstinspires.ftc.teamcode.Util.Constants.Turret.*;
import static org.firstinspires.ftc.teamcode.Util.IDs.Turret.*;
import static org.firstinspires.ftc.teamcode.Util.Tuning.*;
import static org.firstinspires.ftc.teamcode.Util.Tuning.Turret.*;
import static org.firstinspires.ftc.teamcode.Util.RobotStates.Turret.*;

import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Util.PIDController;
import org.firstinspires.ftc.teamcode.Vision.Vision;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;

public class Turret {
    private DcMotorEx spinMotor;
    private DcMotorEx shootMotor;
    private Servo hoodServo;
    private final PIDController spinController = new PIDController(TURRET_SPIN_P, TURRET_SPIN_I, TURRET_SPIN_D);
    private final PIDController aimController = new PIDController(TURRET_AIM_P, TURRET_AIM_I, TURRET_AIM_D);
    private final PIDController shootController = new PIDController(TURRET_SHOOT_P, TURRET_SHOOT_I, TURRET_SHOOT_D);
    private double targetPos;
    private double shootSpeed;

    private double correction = 0;

    private Vision vision;

    private Servo led;

    private Telemetry telemetry;

    public void init(HardwareMap hardwareMap, Vision vision, Telemetry _telemetry) {
        spinMotor = hardwareMap.get(DcMotorEx.class, TURRET_SPIN_MOTOR_ID);
        shootMotor = hardwareMap.get(DcMotorEx.class, TURRET_SHOOT_MOTOR_ID);

        spinMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shootMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        spinMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shootMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        spinMotor.setDirection(SPIN_MOTOR_DIRECTION);
        shootMotor.setDirection(SHOOT_MOTOR_DIRECTION);

        spinMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shootMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        shootMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(TURRET_SHOOT_P, TURRET_SHOOT_I, TURRET_SHOOT_D, TURRET_SHOOT_F));

        hoodServo = hardwareMap.get(Servo.class, HOOD_SERVO_ID);

        hoodServo.setDirection(HOOD_SERVO_DIRECTION);

        this.vision = vision;

        this.led = hardwareMap.get(Servo.class, LED_ID);

        telemetry = _telemetry;

        targetPos = 0;

        shootSpeed = 0;
    }

    /**
     * Set the speed of the turret spin
     * @param speed speed of turret in turret revolutions per second
     */
    public void spinTurret(double speed) {
        spinMotor.setVelocity(-speed * TICKS_PER_TURRET_REVOLUTION);
    }

    /**
     * Set the speed of the shooter spin
     * @param speed speed of shooter (1-0)
     */
    public void shootTurret(double speed) {
        shootMotor.setPower(speed);
        telemetry.addData("Target Shooter Speed: ", speed);
        led.setPosition(1.0);
    }

    /**
     * Set the speed to the shooting motor
     * @param speed speed (FULL, HALF, or STOP)
     */
    public void shootTurret(TurretSpeeds speed) {
        double targetSpeed;

        switch (speed) {
            case FULL -> {
                targetSpeed = SHOOTER_FULL_SPEED;
//                led.setPosition(0.5);
            }
            case HALF -> {
                targetSpeed = SHOOTER_HALF_SPEED;
//                led.setPosition(0.388);
            }
            case STOP -> {
                targetSpeed = SHOOTER_STOP_SPEED;
//                led.setPosition(0.288);
            }
            default -> {
                targetSpeed = 0;
//                led.setPosition(Math.random() * 0.445 + 0.277);
            }
        }

        shootMotor.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(TURRET_SHOOT_P, TURRET_SHOOT_I, TURRET_SHOOT_D, TURRET_SHOOT_F));

        shootMotor.setVelocity(targetSpeed);

        if (targetSpeed > 15 + shootMotor.getVelocity()) {
            this.led.setPosition(0.388);
        } else if (targetSpeed + 15 < shootMotor.getVelocity()) {
            this.led.setPosition(0.288);
        } else {
            this.led.setPosition(0.5);
        }
//        if (shootMotor.getPower() == 0) {
//            shootMotor.setPower(targetSpeed / 2363.63636);
//            shootSpeed = targetSpeed / 2363.63636;
//        if (Math.abs(shootMotor.getVelocity() - targetSpeed) < 200) {
//            double calc = shootController.calculate(targetSpeed, shootMotor.getVelocity());
//            shootMotor.setPower(Math.max(shootSpeed + calc, targetSpeed / 2363.63636));
//            shootSpeed = shootSpeed + calc;
//            telemetry.addData("Target speed", targetSpeed);
//            telemetry.addData("Calc from shoot", calc);
//        } else {
            telemetry.addData("Target speed", targetSpeed);
//            telemetry.addData("Calc from shoot", "None");
//
//        }
        telemetry.addData("Speed", shootMotor.getVelocity());
//
    }

    /**
     * Sets the target position for the turret
     * @param _targetPos the target position, in turret revolutions
     */
    public void setTargetPos(double _targetPos) {
        targetPos = _targetPos;
    }

    /**
     * Gets the target position
     * @return target position in turret revolutions
     */
    public double getTargetPos() {
        return targetPos;
    }

    /**
     * Gets the position of the spinning motor
     * @return position of spinning motor in turret revolutions
     */
    public double getSpinPos() {
        return ((double) spinMotor.getCurrentPosition() / TICKS_PER_TURRET_REVOLUTION);
    }

    /**
     * Have the spin motor go to the set target position
     */
    public void goToTargetPos() {
        spinController.setIntegral(
            Math.min(spinController.getIntegral(), TICKS_PER_TURRET_REVOLUTION * 3)
        );
        double calc = spinController.calculate(
            targetPos,
            spinMotor.getCurrentPosition() / TICKS_PER_TURRET_REVOLUTION
        );

        telemetry.addData("Calculation: ", calc);

        this.spinMotor.setPower(Math.max(-0.5, Math.min(0.5, -calc)));

        telemetry.addData("Speed", shootMotor.getVelocity());
    }

    /**
     * Sets the position for the servo to go to
     * @param state state for the hood to go to (HIGH, HALF, or LOW)
     */
    public void setHoodServoPos(HoodStates state) {
        switch (state) {
            case HIGH -> hoodServo.setPosition(HOOD_HIGH);
            case HALF -> hoodServo.setPosition(HOOD_HALF);
            default   -> hoodServo.setPosition(HOOD_LOW );
        }
    }

    /**
     * Sets the position for the servo to go to
     * @param angle angle to go to
     */
    public void setHoodServoPos(double angle) {
        hoodServo.setPosition(angle);
    }

    /**
     * Sets the correction from drivetrain
     * @param correction the amount to correct by
     */
    public void setCorrection(double correction) {
        this.correction = correction;
    }

    /**
     * Runs a vision loop to target april tags
     */
    public void visionLoop(){
        AprilTagDetection detection = vision.getDetection();
        if (detection == null) {
            telemetry.addData("Error", "Correcting by " + this.correction);
            setTargetPos((getSpinPos() + correction) % 1);
            return;
        } else if (detection.ftcPose == null) {
            telemetry.addData("Error", "Error");
            return;
        }
        double error = detection.ftcPose.bearing;
        telemetry.addData("Error", error);

        double calc = aimController.calculate(0, error);

        setTargetPos((getSpinPos() + calc) % 1);
    }
}
