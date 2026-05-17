package org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompSubsystems;

import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesFeeder.FunFeederClosedPos;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesFeeder.FunFeederOpenPos;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.qualcomm.robotcore.hardware.Servo;

public class FirstCompFeeder {

    public Servo lf, rf;

    public FirstCompFeeder(Servo lf, Servo rf){
        this.lf = lf;
        this.rf = rf;

        rf.setDirection(Servo.Direction.REVERSE);
        lf.setDirection(Servo.Direction.FORWARD);
    }

    public void FunFeederClosed(){
        lf.setPosition(FunFeederClosedPos);
        rf.setPosition(FunFeederClosedPos);
    }

    public void FunFeederOpen(){
        lf.setPosition(FunFeederOpenPos);
        rf.setPosition(FunFeederOpenPos);
    }

    public Action Feederclosed(){return new InstantAction(this::FunFeederClosed);}
    public Action Feederopen(){return new InstantAction(this::FunFeederOpen);}

}
