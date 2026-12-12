package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.Util.Tuning.*;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystem.Turret;
import org.firstinspires.ftc.teamcode.Util.ControlScheme;
import org.firstinspires.ftc.teamcode.Util.RobotStates;
import org.firstinspires.ftc.teamcode.Util.Toggle;
import org.firstinspires.ftc.teamcode.Vision.Vision;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

//@TeleOp
@Disabled
public class PIDTuner extends OpMode {

    private final Turret turret = new Turret();
    private Toggle turretToggle;

    public Vision vision;
    private Toggle shootToggle;


    double[] increments = {0.0001, 0.001, 0.01, 0.1, 1, 10};
    int incrementsIndex = 3;

    @Override
    public void init() {
        ControlScheme.initDriver(gamepad1);
        ControlScheme.initOperator(gamepad2);

        vision = new Vision(hardwareMap);


        this.turret.init(hardwareMap, vision, telemetry);
        this.turretToggle = new Toggle(ControlScheme.VISION_TOGGLE);

        this.shootToggle = new Toggle(ControlScheme.SHOOT_TURRET_HALF);
    }

    @Override
    public void loop() {

//        telemetry.addData("Loop begin", 0);

        if (turretToggle.activate()) {
            this.turret.visionLoop();
        } else if (Math.abs(ControlScheme.SPIN_TURRET_Y.get()) + Math.abs(ControlScheme.SPIN_TURRET_X.get()) > 0.1){
            this.turret.setTargetPos(
                Math.max(Math.min(
                    (Math.atan2(
                        -ControlScheme.SPIN_TURRET_Y.get(), -ControlScheme.SPIN_TURRET_X.get()
                    ) / (Math.PI * 2)),
                1), -1)
            ); // Div by 2pi to turn radians into revolutions
        }

        this.turret.goToTargetPos();

        telemetry.addData("Current Pos: ", turret.getSpinPos());
        telemetry.addData("Desired Pos: ", turret.getTargetPos());


        if (ControlScheme.SHOOT_TURRET_FULL.get()) {
            this.turret.shootTurret(RobotStates.Turret.TurretSpeeds.FULL);
        } else if (shootToggle.activate()) {
            this.turret.shootTurret(RobotStates.Turret.TurretSpeeds.HALF);
        } else if (ControlScheme.SHOOT_TURRET_STOP.get()) {
            this.turret.shootTurret(RobotStates.Turret.TurretSpeeds.STOP);
        } else {
            this.turret.shootTurret(0);
        }

//        if (ControlScheme.TURRET_HOOD_HIGH.get()) {
//            this.turret.setHoodServoPos(RobotStates.Turret.HoodStates.HIGH);
//        } else if (ControlScheme.TURRET_HOOD_HALF.get()) {
//            this.turret.setHoodServoPos(RobotStates.Turret.HoodStates.HALF);
//        } else if (ControlScheme.TURRET_HOOD_LOW.get()) {
//            this.turret.setHoodServoPos(RobotStates.Turret.HoodStates.LOW);
//        } else {
//            telemetry.addData("sad", true);
//        }
        if (gamepad2.yWasPressed()) {
            TURRET_SHOOT_P += increments[incrementsIndex];
        } else if (gamepad2.aWasPressed()){
            TURRET_SHOOT_P -= increments[incrementsIndex];
        } else if (gamepad2.bWasPressed()){
            TURRET_SHOOT_F += increments[incrementsIndex];
        } else if (gamepad2.xWasPressed()){
            TURRET_SHOOT_F -= increments[incrementsIndex];
        }

        if (gamepad2.rightStickButtonWasPressed()) {
            incrementsIndex += 1;
        } else if (gamepad2.leftStickButtonWasPressed()) {
            incrementsIndex -= 1;
        }

        telemetry.addLine(
            "P: " + TURRET_SHOOT_P +
            "\nF: " + TURRET_SHOOT_F +
            "\nIncrement: " + increments[incrementsIndex]
        );


        AprilTagDetection det = vision.getDetection();

        if (det != null) {
            telemetry.addData("Vision Detection: ", ((AprilTagSingleDetection) det).id);
        }
    }
}