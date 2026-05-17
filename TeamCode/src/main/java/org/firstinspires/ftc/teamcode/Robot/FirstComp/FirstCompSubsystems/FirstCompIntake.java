package org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompSubsystems;

import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesIntake.IntakeOff;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesIntake.IntakeOn;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesIntake.IntakeShoot;

import com.qualcomm.robotcore.hardware.DcMotorEx;

public class FirstCompIntake {

    public DcMotorEx oi, ii;

    public FirstCompIntake(DcMotorEx oi, DcMotorEx ii) {
        this.oi = oi;
        this.ii = ii;

        oi.setDirection(DcMotorEx.Direction.FORWARD);
        ii.setDirection(DcMotorEx.Direction.FORWARD);
    }

    public void SetIntakePower(double p){
        oi.setPower(p * .7);
        ii.setPower(p);
    }

    public void IntakeOff(){
        oi.setPower(IntakeOff);
        ii.setPower(IntakeOff);
    }

    public void IntakeShoot(){
        oi.setPower(IntakeShoot * .7);
        ii.setPower(IntakeShoot);
    }

    public void IntakeOn(){
        oi.setPower(IntakeOn * .7);
        ii.setPower(IntakeOn);
    }
}
