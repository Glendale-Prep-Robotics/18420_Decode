package org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems;

import com.qualcomm.robotcore.hardware.AnalogInput;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class SensorGroup {

    AnalogInput one, two;
    Telemetry t;

    public SensorGroup(AnalogInput one, AnalogInput two){
        this.one = one;
        this.two = two;
    }

    public boolean voltageLowerThan(double threshold){
        boolean isOne = one.getVoltage() < threshold;
        boolean isTwo = two.getVoltage() < threshold;

        return isOne || isTwo;
    }

    public boolean voltageHigherThan(double threshold){
        boolean isOne = one.getVoltage() > threshold;
        boolean isTwo = two.getVoltage() > threshold;
        
        return isOne || isTwo;
    }
}