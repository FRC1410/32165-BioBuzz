package org.firstinspires.ftc.teamcode.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Subsystem.Drivetrain;
import org.firstinspires.ftc.teamcode.Subsystem.Intake;
import org.firstinspires.ftc.teamcode.Subsystem.Turret;
import org.firstinspires.ftc.teamcode.Util.RobotStates;
import org.firstinspires.ftc.teamcode.Vision.Vision;

@Autonomous
public class MoveTimeBasedAuto extends LinearOpMode {
    private final Drivetrain drivetrain = new Drivetrain();

    private final Intake intake = new Intake();

    private Vision vision;
    private final Turret turret = new Turret();


    public void runOpMode() {
        intake.init(hardwareMap);
        vision = new Vision(hardwareMap);
        turret.init(hardwareMap, vision, telemetry);
        drivetrain.init(hardwareMap, turret);

        drivetrain.mechanumDrive(1, 1, 0, false);
        sleep(1000);
        drivetrain.mechanumDrive(0, 0, 0, false);
    }
}
