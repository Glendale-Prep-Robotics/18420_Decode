package org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompTeleOp;

import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompAuto.Auto.colorSelector;
import static org.firstinspires.ftc.teamcode.RobotConstants.kTurn;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesFeeder.FunFeederDelay;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesFeeder.FunShooterTime;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.MecanumDrive;
import org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompSubsystems.FirstCompFeeder;
//import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompSubsystems.FirstCompHood;
import org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompSubsystems.FirstCompIntake;
import org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompSubsystems.FirstCompShooter;

import org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompAuto.Auto;

import java.util.List;

@Config
public class FirstCompHWMap {

    public double Intakehalfspeed = .5;
    public double offset = 2;

    public static double mapRange(double a1, double a2, double b1, double b2, double s){
        return b1 + ((s - a1)*(b2 - b1))/(a2 - a1);
    }

    HardwareMap hw = null;
    //check

    DcMotorEx SL,SR, OI,II;
    Servo lf, rf, lh, rh;
    Telemetry t;
    Servo ll, rl;

    FirstCompFeeder feed;
    FirstCompHood hood;
    FirstCompShooter shoot;
    FirstCompIntake intake;

    Limelight3A limelight;
    LLResult lastResult = null;

    public MecanumDrive drive = null;

    public FirstCompHWMap(){}

    public void init(HardwareMap hmap, Telemetry t) {
        hw = hmap;
        this.t = t;

        SL = hw.get(DcMotorEx.class, "SL");
        SR = hw.get(DcMotorEx.class, "SR");
        II = hw.get(DcMotorEx.class, "II");
        OI =  hw.get(DcMotorEx.class, "OI");
        lf = hw.get(Servo.class, "LF");
        rf = hw.get(Servo.class, "RF");
        lh = hw.get(Servo.class, "LH");
        rh = hw.get(Servo.class, "RH");
        ll = hw.get(Servo.class, "LL");
        rl = hw.get(Servo.class, "RL");

        limelight = hw.get(Limelight3A.class, "limelight");
        limelight.pipelineSwitch(8);
        limelight.start();

        feed = new FirstCompFeeder(lf, rf);
        hood = new FirstCompHood(lh, rh);
        shoot = new FirstCompShooter(SL, SR, t);
        intake = new FirstCompIntake(OI, II);

        ll.setPosition(mapRange(1225, 1625, .277, .6, SL.getVelocity()));
        rl.setPosition(mapRange(1225, 1625, .277, .6, SL.getVelocity()));


        drive = new MecanumDrive(hmap, new Pose2d(0, 0, 0));
    }

        public void SetLightsforIntake(double l){
            ll.setPosition(l);
            rl.setPosition(l);
        }

        public void setLightsForShooter(){
            ll.setPosition(mapRange(1225, 1625, .277, .6, SL.getVelocity()));
            rl.setPosition(mapRange(1225, 1625, .277, .6, SL.getVelocity()));
        }
        public class SetLightsForShooter implements Action{
            ElapsedTime clock = null;
            @Override
            public boolean run(@NonNull TelemetryPacket telemetryPacket) {
                if (clock == null){
                    clock = new ElapsedTime();
                }
                setLightsForShooter();
                return clock.seconds() < 25;
            }
        }
        public Action setLightsforShooter(){return new SetLightsForShooter();}

        //Hood
        public Action setHoodUp(){return hood.HoodUp();}
        public Action setHoodDown(){return hood.HoodDown();}
        public Action setHoodHalf(){return hood.HoodHalf();}
        //Feeder
        public Action FeederClosed(){return feed.Feederclosed();}
        public Action FeederOpen(){return feed.Feederopen();}
        //Shooter
        public Action ShooterOn(){
        if (Auto.teamSide == Auto.AutoSelector.CLOSE) {
            return shoot.ShooterOnClose();
        } else {
            return shoot.Shooteronfar();
        }
        }
        public Action WaitforVelo(){
        if (Auto.teamSide == Auto.AutoSelector.CLOSE){
            return shoot.waitforCloseVelo();
        }
        else {
            return shoot.waitforFarVelo();
        }
        }

        public void intakeOn(){
            intake.IntakeOn();
        }
        public Action IntakeOn(){
            return new InstantAction(this::intakeOn);
        }
        public void intakeOff(){
            intake.IntakeOff();
        }
        public Action IntakeOff(){
            return new InstantAction(this::intakeOff);
        }
        public void intakeShoot(){
            intake.IntakeShoot();
        }
        public Action IntakeShoot(){
            return new InstantAction(this::intakeShoot);
        }

        boolean foundAprilTag(){
        return lastResult.isValid();
    }

        public double autoAlign() {
            lastResult = limelight.getLatestResult();
            double turn = 0;
            if (foundAprilTag()) {
                List<LLResultTypes.FiducialResult> fiducialResults = lastResult.getFiducialResults();
                for (LLResultTypes.FiducialResult fr : fiducialResults) {
                    fr.getFiducialId();
                    if ( fr.getFiducialId() == 20 && colorSelector == Auto.ColorSelector.BLUE) {
                        t.addData("Found April Tag ID?",fr.getFiducialId());
                        turn = kTurn * (lastResult.getTx() + offset); //keeps it centered
                    } else if (fr.getFiducialId() == 24 && colorSelector == Auto.ColorSelector.RED) {
                        t.addData("Found April Tag?",fr.getFiducialId());
                        turn = kTurn * (lastResult.getTx() - offset); //keeps it centered
                    }
                }
            }
            t.addData("Found April Tag?",foundAprilTag());
            t.addData("pipeline",limelight.getStatus().getPipelineIndex());

            return turn;
        }
    // not sure if this works
    public Action setHood() {
        if (Auto.teamSide == Auto.AutoSelector.CLOSE) {
            return setHoodDown();
        } else {
            return setHoodUp();
        }
    }

        public Action ActivateShooter(){
            return new SequentialAction(
                    IntakeOff(),
                    FeederClosed(),
                    new SleepAction(FunFeederDelay),
                    setHood(),
                    ShooterOn()
            );

        }
        public Action Shoot(){
            return new SequentialAction(
                    IntakeOff(),
                    new SleepAction(.1),
                    FeederOpen(),
                    WaitforVelo(),
                    new SleepAction(.2),
                    IntakeShoot(),
                    new SleepAction(FunShooterTime),
                    FeederClosed(),
                    new SleepAction(.2),
                    IntakeOn()
            );
        }
        public Action DeactivateShooter(){
            return new SequentialAction(
                    ShooterOff(),
                    setHoodDown()
            );

        }
        public Action ShooterOff(){return shoot.Shooteroff();}



}
