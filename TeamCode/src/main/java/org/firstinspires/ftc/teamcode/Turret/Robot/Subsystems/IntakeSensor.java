package org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems;

import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.minimumDelay;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.minimumShootingDelay;

import com.qualcomm.hardware.rev.RevColorSensorV3;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.util.ElapsedTime;

import dev.nextftc.core.subsystems.Subsystem;
import dev.nextftc.ftc.ActiveOpMode;
import dev.nextftc.hardware.impl.ServoEx;

public class IntakeSensor implements Subsystem {
    public static final IntakeSensor INSTANCE = new IntakeSensor();
    private IntakeSensor(){}
    public double colour = 1.0;
    boolean intakeFull = false, done = false, finish = false;
    public static ServoEx intakeLight = new ServoEx("iL"); //e3

    public static double slotOneDistance = .27, slotTwoDistance = .27, slotThreeDistance = .27;

    public static AnalogInput oneLeft, oneRight, twoLeft, twoRight, threeLeft, threeRight;
    SensorGroup one, two, three;
    ElapsedTime delay = new ElapsedTime();
    ElapsedTime shooting = new ElapsedTime();

    public enum intakeLightMode{OFF, ON}
    public static intakeLightMode mode = intakeLightMode.OFF;

    @Override
    public void initialize(){

        oneLeft = ActiveOpMode.hardwareMap().get(AnalogInput.class, "L1");//e1
        oneRight = ActiveOpMode.hardwareMap().get(AnalogInput.class, "R1");//e0

        twoLeft = ActiveOpMode.hardwareMap().get(AnalogInput.class, "L2");//c0
        twoRight = ActiveOpMode.hardwareMap().get(AnalogInput.class, "R2");//c2

        threeLeft = ActiveOpMode.hardwareMap().get(AnalogInput.class, "L3"); //c1
        threeRight = ActiveOpMode.hardwareMap().get(AnalogInput.class, "R3"); //c3

        one = new SensorGroup(oneLeft, oneRight);
        two = new SensorGroup(twoLeft, twoRight);
        three = new SensorGroup(threeLeft, threeRight);
    }
    @Override
    public void periodic(){
        double targetColour = 0;

        boolean slot1Full = one.voltageLowerThan(slotOneDistance);
        boolean slot2Full = two.voltageLowerThan(slotTwoDistance);
        boolean slot3Full = three.voltageLowerThan(slotThreeDistance);

        intakeFull = slot1Full && slot2Full && slot3Full;

        if(intakeFull){
            done = delay.seconds() > minimumDelay;
        }else{
            delay.reset();
            done = false;
        }

        if(slot1Full){
            shooting.reset();
            finish = false;
        }else{}

        finish = shooting.seconds() > minimumShootingDelay;

        switch (mode){
            case OFF:
                targetColour = 0;
                break;
            case ON:
                if (intakeFull){
                    targetColour = colour;
                }
                else {
                    targetColour = 0;
                }
                break;
        }
            intakeLight.setPosition(targetColour);
    }
    public boolean intakeFull(){
        return done;
    }

    public boolean doneShooting(){return finish;}
}
