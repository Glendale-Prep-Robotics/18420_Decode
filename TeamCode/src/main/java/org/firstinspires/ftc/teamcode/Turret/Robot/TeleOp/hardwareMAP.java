package org.firstinspires.ftc.teamcode.Turret.Robot.TeleOp;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Turret;

import dev.nextftc.hardware.impl.MotorEx;
import dev.nextftc.hardware.impl.ServoEx;

public class hardwareMAP {
    HardwareMap hw = null;
    Telemetry telemetry;

    public Follower follower;

    public  DcMotorEx intakeBottom, intakeTop, leftShooter, rightShooter;
    public  MotorEx intakeBottomEx, intakeTopEx, leftShooterEx, rightShooterEx;

    public Servo leftHood, rightHood, leftFeeder, rightFeeder, leftTurret, rightTurret, limelightServo, leftLight, rightLight;
    public ServoEx leftHoodEx, rightHoodEx, leftFeederEx, rightFeederEx, leftTurretEx, rightTurretEx;

    public Turret turret;
    public Intake intake;

    public void init(HardwareMap hMap, Telemetry t) {
        hw = hMap;
        telemetry = t;

//        intakeTop = hw.get(DcMotorEx.class, "it"); //c2
//        intakeBottom = hw.get(DcMotorEx.class, "ib"); // c3
//        leftShooter = hw.get(DcMotorEx.class, "ls"); //e2
//        rightShooter = hw.get(DcMotorEx.class, "rs"); //e3
//
//        leftHood = hw.get(Servo.class, "lh"); //e5
//        rightHood = hw.get(Servo.class, "rh"); //e2
//        leftFeeder = hw.get(Servo.class, "lf"); //c1
//        rightFeeder = hw.get(Servo.class, "rf"); //e1
//        leftTurret = hw.get(Servo.class ,"lt"); //c0
//        rightTurret = hw.get(Servo.class, "rt"); //e0
//        limelightServo = hw.get(Servo.class, "ll"); //e3
//        leftLight = hw.get(Servo.class, "lL"); //c3
//        rightLight = hw.get(Servo.class, "rL"); //e4
//
//        limelightServo.setDirection(Servo.Direction.REVERSE);
//
//        intakeTopEx = new MotorEx(intakeTop);
//        intakeBottomEx = new MotorEx(intakeBottom);
//        leftShooterEx = new MotorEx(leftShooter);
//        rightShooterEx = new MotorEx(rightShooter);
//
//        leftHoodEx = new ServoEx(leftHood);
//        rightHoodEx = new ServoEx(rightHood);
//        leftFeederEx = new ServoEx(leftFeeder);
//        rightFeederEx = new ServoEx(rightFeeder);
//        leftTurretEx = new ServoEx(leftTurret);
//        rightTurretEx = new ServoEx(rightTurret);
    }

    public void start(){
        leftTurret.setPosition(0);
        rightTurret.setPosition(0);

        leftLight.setPosition(.772);
        rightLight.setPosition(.772);
    }
}