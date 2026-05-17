package org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompSubsystems;

import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesShooter.CloseShootVelo;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesShooter.FunShootOff;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesShooter.FarShootVelo;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesShooter.fd;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesShooter.ff;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesShooter.fp;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesShooter.fi;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.InstantAction;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

import org.firstinspires.ftc.robotcore.external.Telemetry;

import dev.nextftc.core.commands.Command;
import dev.nextftc.core.commands.utility.LambdaCommand;
import kotlin.jvm.internal.Lambda;

public class FirstCompShooter {

    DcMotorEx sl, sr;
    Telemetry t;
    double referenceaccel = 0;
    double Funtarget = 0;
    double tolerance = 20;
    double targetVelocity = 0;

    public FirstCompShooter(DcMotorEx sl, DcMotorEx sr, Telemetry t){

//        pid = new PIDController(fp, fi , fd);
//        pid.setPID(fp,fi,fd);

        this.sl = sl;
        this.sr = sr;
        this.t = t;
        this.targetVelocity = 0;

         PIDFCoefficients pidcoef = new PIDFCoefficients(fp,fi,fd,ff);

        sl.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidcoef);
        sr.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidcoef);
//
//        sl.getPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER);
//        sr.getPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER);
//
//        sl.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
//        sr.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

        sl.setDirection(DcMotorEx.Direction.REVERSE);
        sr.setDirection(DcMotorEx.Direction.FORWARD);

        sl.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        sr.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);

        sl.setVelocity(targetVelocity);
        sr.setVelocity(targetVelocity);

    }

//    public void FunUpdate(){
//
//        pid.setPID(fp,fi,fd);
//
//        double output;
//
//        if (sl.getVelocity() >= Funtarget){
//
//            sl.setVelocity(Funtarget);
//            sr.setVelocity(Funtarget);
//        }else{
//            output = pid.calculate(sl.getVelocity(), Funtarget);
//
//            sl.setPower(output);
//            sr.setPower(output);
//        }
//    }

    public void ShooterFar(){
//        Funtarget = FunShootVelo;
        sl.setVelocity(FarShootVelo);
        sr.setVelocity(FarShootVelo);
    }

    public void ShooterClose(){
        sl.setVelocity(CloseShootVelo);
        sr.setVelocity(CloseShootVelo);
    }

    public void ShooterOff(){
//        Funtarget = FunShootOff;
        sl.setVelocity(FunShootOff);
        sr.setVelocity(FunShootOff);
    }

    public Action Shooteronfar(){return new InstantAction(this::ShooterFar);}
    public Action Shooteroff(){return new InstantAction(this::ShooterOff);}
    public Action ShooterOnClose(){return new InstantAction(this:: ShooterClose);}

    public class WaitforFarVelo implements Action {

        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {

            return FarShootVelo * .95 > sl.getVelocity();
        }
    }

    public class WaitforCloseVelo implements Action {

        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            return CloseShootVelo * .95 > sl.getVelocity();
        }
    }

    public Action waitforCloseVelo(){
        return new WaitforCloseVelo();
    }
    public Action waitforFarVelo(){
        return new WaitforFarVelo();
    }

    Command something = new LambdaCommand()
            .setUpdate(() -> {
                sl.setVelocity(targetVelocity);
                sr.setVelocity(targetVelocity);
            });


}