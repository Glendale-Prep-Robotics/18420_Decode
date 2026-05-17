package org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems;

import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.blueGoal;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.redGoal;

import com.acmerobotics.dashboard.config.Config;

import org.firstinspires.ftc.teamcode.Turret.Robot.Globals;

import dev.nextftc.core.subsystems.Subsystem;
import dev.nextftc.extensions.pedro.PedroComponent;
import dev.nextftc.hardware.controllable.MotorGroup;
import dev.nextftc.hardware.impl.MotorEx;

@Config
public class Intake implements Subsystem {

    public static final Intake INSTANCE = new Intake();
    private Intake(){}
    public static MotorEx topIntake = new MotorEx("it").reversed();
    public static MotorEx bottomIntake = new MotorEx("ib").reversed();
    static MotorGroup intakeGroup = new MotorGroup(topIntake, bottomIntake);

    public enum intakeMode{
        ON,
        OFF,
        OUT
    }
    public static intakeMode mode = intakeMode.OFF;
    public static double onPower = 1;
    public static double offPower = 0;
    public static double feedPower = 0.7;
    @Override
    public void periodic(){
        double intakePower = 0;
        switch (mode){
            case ON:
                intakePower = onPower;
                break;
            case OFF:
                intakePower = offPower;
                break;
            case OUT:
                intakePower = -onPower;
                break;
        }
        if (intakeGroup.getPower() == intakePower){

        }else{
        intakeGroup.setPower(intakePower);
        }
    }

    public static void refreshIntake(){
        double distance = PedroComponent.follower().getPose().distanceFrom((Globals.alliance == Globals.Alliance.red? redGoal: blueGoal)) * .0254;
        if( (distance > 1.7) && (Feeder.mode == Feeder.feederMode.OPEN)){
            onPower = feedPower;
        } else if(Feeder.mode == Feeder.feederMode.OPEN){
            onPower = 0.8;
        } else {
            onPower = 1;
        }
    }
}