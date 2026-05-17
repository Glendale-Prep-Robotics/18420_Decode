package org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems;

import com.acmerobotics.dashboard.config.Config;

import dev.nextftc.core.subsystems.Subsystem;
import dev.nextftc.hardware.impl.ServoEx;

@Config
public class FlywheelLight implements Subsystem {
    public static final FlywheelLight INSTANCE = new FlywheelLight();
    private FlywheelLight(){}
    public static double readyColour = 0;
    public static ServoEx flywheelLight = new ServoEx("fL");

    public enum flywheelLightMode{
        OFF,
        ON
    }
    public static flywheelLightMode mode = flywheelLightMode.OFF;

    @Override
    public void periodic(){
        double targetColour = 0;
        switch (mode){
            case OFF:
                targetColour = 0;
                break;
            case ON:
                targetColour = readyColour;
                break;
        }
        if (flywheelLight.getPosition() == targetColour){

        }else {
            flywheelLight.setPosition(targetColour);
        }
    }
    public static void refreshFlywheelLights(){
        if (Shooter.INSTANCE.shooterGroup.getVelocity() >= 0.98*Shooter.velocity){
            readyColour = 0.5;
        } else {
            readyColour = .28;
        }
    }
}