package org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompSubsystems;

import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesHood.FunHoodDownPos;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesHood.FunHoodHalfPos;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesHood.FunHoodUpPos;

import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.qualcomm.robotcore.hardware.Servo;

public class FirstCompHood {

    public Servo hl,hr;

    public FirstCompHood(Servo hl, Servo hr){

        this.hl = hl;
        this.hr = hr;

        hl.setDirection(Servo.Direction.REVERSE);
    }

    public void FunHoodUp(){
        hl.setPosition(FunHoodUpPos);
        hr.setPosition(FunHoodUpPos);
    }

    public void FunHoodHalf(){
        hl.setPosition(FunHoodHalfPos);
        hr.setPosition(FunHoodHalfPos);
    }

    public void FunHoodDown(){
        hl.setPosition(FunHoodDownPos);
        hr.setPosition(FunHoodDownPos);
    }

    public Action HoodUp(){return new InstantAction(this::FunHoodUp);}
    public Action HoodDown(){return new InstantAction(this::FunHoodDown);}
    public Action HoodHalf(){return new InstantAction(this::FunHoodHalf);}

}
