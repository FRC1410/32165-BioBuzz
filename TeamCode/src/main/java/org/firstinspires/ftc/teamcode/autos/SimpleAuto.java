package org.firstinspires.ftc.teamcode.autos;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Subsystem.Intake;
import org.firstinspires.ftc.teamcode.Subsystem.Turret;
import org.firstinspires.ftc.teamcode.Util.RobotStates;
import org.firstinspires.ftc.teamcode.Vision.Vision;
import org.firstinspires.ftc.teamcode.dynamite.DynOpMode;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Autonomous
public class SimpleAuto extends DynOpMode {
    @Override
    public boolean loadFromUSB() {
        return false;
    }
    @Override
    public String getScriptPath() {
        return "SimpleAuto.dyn";
    }
    @Override
    public Follower buildFollower() {
        return Constants.create(hardwareMap);
    }

    Turret turret = new Turret();
    Intake intake = new Intake();
    Vision vision;

    @Override
    public void onInit() {
        vision = new Vision(hardwareMap);

        turret.init(hardwareMap, vision, newTelemetry);

        intake.init(hardwareMap);

        registerJFunc("spoolShooter",this::spoolShooter);
        registerJFunc("stopShooter",this::stopShooter);
        registerJFunc("feedShooter",this::feedShooter);
        registerJFunc("stopFeed",this::stopFeed);
    }

    public void spoolShooter(){
        turret.shootTurret(RobotStates.Turret.TurretSpeeds.HALF);
    }
    public void feedShooter(){
        intake.runIntake(1);
        intake.runTransfer(1);
    }
    public void stopShooter(){
        turret.shootTurret(RobotStates.Turret.TurretSpeeds.STOP);
    }
    public void stopFeed(){
        intake.runIntake(0);
        intake.runTransfer(0);
    }

    @Override
    public void onLoop() {}
    @Override
    public void updateFollower() {}
}
