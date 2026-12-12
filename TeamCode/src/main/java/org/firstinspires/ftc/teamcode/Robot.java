package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.rev.RevBlinkinLedDriver;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystem.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystem.Intake;
import org.firstinspires.ftc.teamcode.Subsystem.Turret;
import org.firstinspires.ftc.teamcode.Util.ControlScheme;
import org.firstinspires.ftc.teamcode.Util.RobotStates;
import org.firstinspires.ftc.teamcode.Util.Toggle;
import org.firstinspires.ftc.teamcode.Vision.Vision;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

@TeleOp
public class Robot extends OpMode {
    private final Drivetrain drivetrain = new Drivetrain();

    private final Intake intake = new Intake();

    private final Turret turret = new Turret();
    private Toggle turretToggle;
    private Toggle shootToggle;

    public Vision vision;

    @Override
    public void init() {
        ControlScheme.initDriver(gamepad1);
        ControlScheme.initOperator(gamepad2);

        vision = new Vision(hardwareMap);

        this.drivetrain.init(hardwareMap, turret);

        this.intake.init(hardwareMap);

        this.turret.init(hardwareMap, vision, telemetry);
        this.turretToggle = new Toggle(ControlScheme.VISION_TOGGLE);
        this.shootToggle = new Toggle(ControlScheme.SHOOT_TURRET_HALF);
    }

    @Override
    public void loop() {
        this.drivetrain.mechanumDrive(
            ControlScheme.DRIVE_STRAFE.get(),
            ControlScheme.DRIVE_FB.get(),
            ControlScheme.DRIVE_ROTATE.get(),
            ControlScheme.DRIVE_SLOW_MODE.get()
        );

        this.intake.runIntake(
                ControlScheme.INTAKE.get() - ControlScheme.OUTTAKE.get()
        );

        if (ControlScheme.TRANSFER.get() > 0.5) {
            this.intake.runTransfer(0.6);
        } else if (ControlScheme.TRANSFER_REVERSE.get() > 0.5) {
            this.intake.runTransfer(-0.6);
        } else {
            this.intake.runTransfer(0);
        }

//        telemetry.addData("Loop begin", 0);

        if (turretToggle.activate()) {
            this.turret.visionLoop();
        } else if (Math.abs(ControlScheme.SPIN_TURRET_Y.get()) + Math.abs(ControlScheme.SPIN_TURRET_X.get()) > 0.1){
            this.turret.setTargetPos(
//                Math.max(Math.min(
                    (Math.atan2(
                        ControlScheme.SPIN_TURRET_Y.get(), ControlScheme.SPIN_TURRET_X.get()
                    ) / (Math.PI * 2))
//                ,1), -1)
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

        if (ControlScheme.TURRET_HOOD_HIGH.get()) {
            this.turret.setHoodServoPos(RobotStates.Turret.HoodStates.HIGH);
        } else if (ControlScheme.TURRET_HOOD_HALF.get()) {
            this.turret.setHoodServoPos(RobotStates.Turret.HoodStates.HALF);
        } else if (ControlScheme.TURRET_HOOD_LOW.get()) {
            this.turret.setHoodServoPos(RobotStates.Turret.HoodStates.LOW);
        } else {
            telemetry.addData("sad", true);
        }
//        this.turret.setHoodServoPos(gamepad2.left_trigger);
//        telemetry.addData("Servo pos", gamepa2.left_trigger);

//        telemetry.addData("Loop end", 0);


        AprilTagDetection det = vision.getDetection();

        if (det != null) {
            telemetry.addData("Vision Detection: ", ((AprilTagSingleDetection) det).id);
        }
    }
}