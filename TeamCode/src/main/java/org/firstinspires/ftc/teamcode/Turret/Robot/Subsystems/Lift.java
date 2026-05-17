package org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems;

import com.acmerobotics.dashboard.config.Config;

import dev.nextftc.core.commands.Command;
import dev.nextftc.core.subsystems.Subsystem;
import dev.nextftc.hardware.impl.ServoEx;
import dev.nextftc.hardware.positionable.SetPositions;
@Config
public class Lift implements Subsystem {

    public static double extended = .4;
    public static double retracted = 0.275;

    public static final Lift INSTANCE = new Lift();
    private Lift(){}

    public enum liftMode{
        RETRACTED,
        EXTENDED
    }

    public static liftMode mode = liftMode.RETRACTED;
    public static ServoEx ll = new ServoEx("leftLift");
    public static ServoEx rl = new ServoEx("rightLift");
    @Override
    public void periodic(){
        switch (mode){
            case RETRACTED:
                ll.setPosition(retracted);
                rl.setPosition(retracted);
                break;
            case EXTENDED:
                ll.setPosition(extended);
                rl.setPosition(extended);
                break;
        }
    }
}