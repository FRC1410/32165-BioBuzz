package org.firstinspires.ftc.teamcode.Util;

public class Tuning {
    public interface Turret{
        double TURRET_SPIN_P = 1.5;
        double TURRET_SPIN_I = 0.0;
        double TURRET_SPIN_D = 0.0;

        double TURRET_AIM_P = 1.0;
        double TURRET_AIM_I = 0.001;
        double TURRET_AIM_D = 0.05;

        double TURRET_SHOOT_P = 0.002 / 2363.63636;
        double TURRET_SHOOT_I = 0;
        double TURRET_SHOOT_D = 0.004 / 2363.63636;
    }
}
