package org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems;

import com.acmerobotics.dashboard.config.Config;

import org.firstinspires.ftc.teamcode.Turret.Robot.Globals;

import dev.nextftc.core.subsystems.Subsystem;
import dev.nextftc.extensions.pedro.PedroComponent;
import dev.nextftc.hardware.impl.ServoEx;

@Config
public class Lights implements Subsystem {
    public static final Lights INSTANCE = new Lights();
    private Lights(){}
    public static double farColour = 0.7;
    public static double closeColour = 0.5;
    public static double colour = 0;
    public static ServoEx leftLight = new ServoEx("lL");
    public static ServoEx rightLight = new ServoEx("rL");

    public enum lightMode{
        OFF,
        ON
    }
    public static lightMode mode = lightMode.OFF;
    @Override
    public void periodic(){
        double targetColour = 0;
        switch (mode){
            case OFF:
                targetColour = 0;
                break;
            case ON:
                targetColour = colour;
                break;
        }
        if (leftLight.getPosition() == targetColour && rightLight.getPosition() == targetColour){

        }else {
            leftLight.setPosition(targetColour);
            rightLight.setPosition(targetColour);
        }
    }
    public static void refreshLights(){
        double xCord = PedroComponent.follower().getPose().getX();
        double yCord = PedroComponent.follower().getPose().getY();
        if (Lift.mode == Lift.liftMode.EXTENDED){
            colour = 1;
        } else{
        if ((yCord < 30) && (xCord > 40) && (xCord < 100)){
            colour = farColour;
        } else if ((Math.abs((xCord - 72))+60) < yCord) {
            colour = closeColour;
        } else {
            colour = (Globals.alliance == Globals.Alliance.red? 0.28: 0.62);
        }}
    }
}
