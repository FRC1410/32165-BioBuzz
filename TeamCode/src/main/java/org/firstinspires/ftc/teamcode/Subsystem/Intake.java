package org.firstinspires.ftc.teamcode.Subsystem;

import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.FORWARD;
import static com.qualcomm.robotcore.hardware.DcMotorSimple.Direction.REVERSE;
import static org.firstinspires.ftc.teamcode.Util.Constants.TICKS_PER_REVOLUTION;
import static org.firstinspires.ftc.teamcode.Util.IDs.Intake.*;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake{
    private DcMotorEx intakeMotor;
    private DcMotorEx feedMotor;

    public void init(HardwareMap hardwareMap){
        this.intakeMotor = hardwareMap.get(DcMotorEx.class, INTAKE1_MOTOR_ID);
        this.feedMotor = hardwareMap.get(DcMotorEx.class, INTAKE2_MOTOR_ID);

        this.intakeMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        this.feedMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        this.intakeMotor.setDirection(FORWARD);
        this.feedMotor.setDirection(REVERSE);

        this.intakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        this.feedMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void runIntake(double motorSpeeds) {
        this.intakeMotor.setPower(motorSpeeds * .4);
    }
    public void runTransfer(double transferSpeed) {
        this.feedMotor.setPower(transferSpeed * .8);
    }
}