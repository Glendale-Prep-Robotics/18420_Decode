package org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems;

import com.acmerobotics.dashboard.config.Config;

import dev.nextftc.core.commands.Command;
import dev.nextftc.core.commands.utility.LambdaCommand;
import dev.nextftc.core.subsystems.Subsystem;
import dev.nextftc.hardware.impl.ServoEx;

@Config
public class Feeder implements Subsystem {

    public static double feederOpenLeftPos = .12;
    public static double feederClosedLeftPos = .28;
    public static double feederClosedRightPos = 0.12;
    public static double feederOpenRightPos = 0.28;

    public static ServoEx lf = new ServoEx("lf");
    public static ServoEx rf = new ServoEx("rf");//reverse

    public static final Feeder INSTANCE = new Feeder();
    private Feeder(){}

    public enum feederMode{
        CLOSED,
        OPEN,
        INIT
    }

    public static feederMode mode = feederMode.INIT;

    @Override
    public void periodic(){
        double feederTargetLeft = .28;
        double feederTargetRight = .12;
        switch (mode){
            case CLOSED:
                feederTargetLeft = feederClosedLeftPos;
                feederTargetRight = feederClosedRightPos;
                break;
            case OPEN:
                feederTargetLeft = feederOpenLeftPos;
                feederTargetRight = feederOpenRightPos;
                break;
            case INIT:
                break;
        }
        if (lf.getPosition() == feederTargetLeft || rf.getPosition() == feederTargetRight) {

        }else{
            lf.setPosition(feederTargetLeft);
            rf.setPosition(feederTargetRight);
        }
    }
}