package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Subsystem.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystem.Intake;
import org.firstinspires.ftc.teamcode.Subsystem.Turret;
import org.firstinspires.ftc.teamcode.Util.ControlScheme;
import org.firstinspires.ftc.teamcode.Util.RobotStates;
import org.firstinspires.ftc.teamcode.Vision.Vision;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagSingleDetection;

@TeleOp
public class Robot extends OpMode {
    private final Drivetrain drivetrain = new Drivetrain();

    private final Intake intake = new Intake();

    private final Turret turret = new Turret();

    public Vision vision;

    @Override
    public void init() {
        ControlScheme.initDriver(gamepad1);
        ControlScheme.initOperator(gamepad2);
        vision = new Vision(hardwareMap);
        this.turret.init(hardwareMap, vision, telemetry);
        this.drivetrain.init(hardwareMap, turret);

        this.intake.init(hardwareMap);
    }

    @Override
    public void loop() {
        this.drivetrain.mechanumDrive(
            ControlScheme.DRIVE_STRAFE.get(),
            ControlScheme.DRIVE_FB.get(),
            ControlScheme.DRIVE_ROTATE.get(),
            ControlScheme.DRIVE_SLOW_MODE.get()
        );

        telemetry.addData("Loop begin", 0);

        this.turret.visionLoop();

        this.turret.goToTargetPos();
//        this.turret.spinTurret(0.1 * gamepad2.left_trigger);
//        telemetry.addData("SPEED: ", 0.1 * gamepad2.left_trigger);

        telemetry.addData("Current Pos: ", turret.getSpinPos());
        telemetry.addData("Desired Pos: ", turret.getTargetPos());


        if (ControlScheme.SHOOT_TURRET_FULL.get()) {
            this.turret.shootTurret(RobotStates.Turret.TurretSpeeds.FULL);
        } else if (ControlScheme.SHOOT_TURRET_HALF.get()) {
            this.turret.shootTurret(RobotStates.Turret.TurretSpeeds.HALF);
        } else if (ControlScheme.SHOOT_TURRET_STOP.get()) {
            this.turret.shootTurret(RobotStates.Turret.TurretSpeeds.STOP);
        }

        if (ControlScheme.TURRET_HOOD_HIGH.get()) {
            this.turret.setHoodServoPos(RobotStates.Turret.HoodStates.HIGH);
        } else if (ControlScheme.TURRET_HOOD_HALF.get()) {
            this.turret.setHoodServoPos(RobotStates.Turret.HoodStates.HALF);
        } else if (ControlScheme.TURRET_HOOD_LOW.get()) {
            this.turret.setHoodServoPos(RobotStates.Turret.HoodStates.LOW);
        } else {
            telemetry.addData("sad: ", true);
        }

        telemetry.addData("Loop end", 0);


        AprilTagDetection det = vision.getDetection();
        this.intake.runIntake(ControlScheme.INTAKE.get() - ControlScheme.OUTTAKE.get());

        if (det != null) {
            telemetry.addData("Vision Detection: ", ((AprilTagSingleDetection) det).id);
        }
    }
}