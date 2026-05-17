package org.firstinspires.ftc.teamcode.Turret.Robot.Variables;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.geometry.Pose;

@Config
public class Variables {
    public static double gateX = 20, gateY = 66 /*63.75*/, gateHeading = 143; //150;
    public static double gateXRed = 124.25, gateYRed = 64.5/*62.7*/, gateHeadingRed = 35; //30
    public static double xOpen = 10.5;//11;
    public static double yOpen = 60.5; //59;
    public static double xOpenRed = 131;//131.7;
    public static double yOpenRed = 60;//59;

    public static double blueX = 16;
    public static double blueY = 138;
    public static double blueXFar = 10;
    public static double blueYFar = 144;

    public static double redX = 130;
    public static double redY = 125;
    public static double redXFar = 144;
    public static double redYFar = 140;

    public static double shootTime = 0.65;
    public static double intakeTime = 2;
    public static double correctionTime = .5;
    public static double minimumDelay = .1;
    public static double minimumShootingDelay = .1;

    public static double firstGate = 13;
    public static double finalGate = 17.5;

    public static Pose redGoal = new Pose(redX, redY);
    public static Pose redGoalFar = new Pose(redXFar, redYFar);
    public static Pose blueGoal = new Pose(blueX, blueY);
    public static Pose blueGoalFar = new Pose(blueXFar, blueYFar);

    public static double tickToVelo = 0.091;
}