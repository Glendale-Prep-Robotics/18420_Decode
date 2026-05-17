package org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems;

import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.blueGoal;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.redGoal;

import com.acmerobotics.dashboard.config.Config;

import org.firstinspires.ftc.teamcode.Turret.Robot.Globals;

import dev.nextftc.core.subsystems.Subsystem;
import dev.nextftc.extensions.pedro.PedroComponent;
import dev.nextftc.hardware.impl.ServoEx;

@Config
public class Hood implements Subsystem {

    public static double closeLeft = .47; //.45
    public static double farLeft = .5;
    public static double downLeft = .4;
    public static double closeRight = .32; //34
    public static double farRight = .3;
    public static double downRight = .4;
    public static double constantLeft = 0.45;
    public static double constantRight = 0.34;

    public static final Hood INSTANCE = new Hood();
    private Hood(){}

    public static ServoEx hl = new ServoEx("lh");
    public static ServoEx hr = new ServoEx("rh");//reverse

    public enum hoodMode{
        DOWN,
        UP,
        INIT
    }

    public static hoodMode mode = hoodMode.INIT;

    @Override
    public void periodic() {
        double hoodTargetLeft = 0.45;
        double hoodTargetRight = 0.34;
        switch (mode) {
            case DOWN:
                hoodTargetLeft = downLeft;
                hoodTargetRight = downRight;
                break;
            case UP:
                hoodTargetLeft = closeLeft;
                hoodTargetRight = closeRight;
                break;
            case INIT:
                break;
        }
        if (hl.getPosition() == hoodTargetLeft || hr.getPosition() == hoodTargetRight){

        }else {
            hl.setPosition(hoodTargetLeft);
            hr.setPosition(hoodTargetRight);
        }
    }
    public static void refreshHood(){
        double distance = PedroComponent.follower().getPose().distanceFrom((Globals.alliance == Globals.Alliance.red? redGoal: blueGoal));
        if ((distance > 70) && (Hood.mode == hoodMode.UP)){
            closeLeft = farLeft;
            closeRight = farRight;
        } else if ((distance < 30) && (Hood.mode == hoodMode.UP)){
            closeLeft = downLeft;
            closeRight = downRight;
        }else if(Hood.mode == hoodMode.UP){
            closeLeft = constantLeft;
            closeRight = constantRight;
        }else{
            Hood.mode = hoodMode.DOWN;
        }
    }
}