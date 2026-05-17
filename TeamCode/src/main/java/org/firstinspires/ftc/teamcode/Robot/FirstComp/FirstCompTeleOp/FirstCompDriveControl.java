package org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompTeleOp;

import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompAuto.Auto.colorSelector;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesHood.colors;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesShooter.CloseShootVelo;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesShooter.FarShootVelo;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesShooter.fd;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesShooter.ff;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesShooter.fp;
import static org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompVariables.FirstCompVariablesShooter.fi;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompAuto.Auto;

import java.util.ArrayList;
import java.util.List;

@Config
@Disabled
@TeleOp(name = "Drive Control DECODE", group = "TeleOp")
public class FirstCompDriveControl extends OpMode {
    FirstCompHWMap hw = new FirstCompHWMap();

    boolean rbCurrent, rbLast, rbToggle;
    public ElapsedTime clock = new ElapsedTime();
    public static int currentRange = 25;
    public static double currentLowerLimit = 3.2;
    ArrayList<Double> intakeCurrents = new ArrayList<Double>();

    @Override
    public void init() {
        //dont put stuff here if it will make the bot move!!!
    }

    @Override
    public void start(){
        hw.init(hardwareMap, telemetry);
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        clock.reset();
    }

    @Override
    public void loop() {

        if(gamepad1.dpad_left){
            colorSelector = Auto.ColorSelector.BLUE;
        } else if (gamepad1.dpad_right) {
            colorSelector = Auto.ColorSelector.RED;
        }

        hw.intake.SetIntakePower(gamepad2.right_trigger - gamepad2.left_trigger);

        rbCurrent = gamepad2.right_bumper;

        if (rbCurrent && !rbLast){
            rbToggle = !rbToggle;
        }
        if (rbToggle){
            hw.shoot.ShooterFar();
        }
        else {
            hw.shoot.ShooterOff();
        }

        rbLast = rbCurrent;

        if (gamepad2.left_bumper){
            hw.hood.FunHoodUp();
            hw.feed.FunFeederOpen();
        }
        else {
            hw.hood.FunHoodDown();
            hw.feed.FunFeederClosed();
        }

        if (gamepad2.bWasPressed()){
            PIDFCoefficients pidcoef = new PIDFCoefficients(fp,fi,fd,ff);
            hw.SL.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidcoef);
            hw.SR.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidcoef);
        }

        double drive = 0;
        double strafe = 0;
        double turn = 0;

        if(gamepad1.a){
            turn = hw.autoAlign();
        }else if (gamepad1.right_bumper){
            turn = -gamepad1.right_stick_x * .5;
            drive = -gamepad1.left_stick_y * .5;
            strafe = -gamepad1.left_stick_x * .5;
        }else{
            turn = -gamepad1.right_stick_x;
            drive = -gamepad1.left_stick_y;
            strafe = -gamepad1.left_stick_x;
        }

        hw.drive.setDrivePowers(new PoseVelocity2d(
                new Vector2d(
                        drive,
                        strafe
                ),
                turn
        ));

        if (intakeCurrents.size() > currentRange){
            intakeCurrents.remove(0);
        }

        intakeCurrents.add(hw.OI.getCurrent(CurrentUnit.AMPS));
        double sum = 0;
        for (double c : intakeCurrents){
            sum += c;
        }
        double currentAverage = sum / intakeCurrents.size();

        if (currentAverage > currentLowerLimit){
            hw.SetLightsforIntake(colors);
        }else {
            hw.SetLightsforIntake(0);
        }

        telemetry.addData("Rvelo", hw.SR.getVelocity());
        telemetry.addData("Lvelo", hw.SL.getVelocity());
        telemetry.addData("HighTarget", FarShootVelo);
        telemetry.addData("LowTarget", CloseShootVelo);
        telemetry.addData("indicator color",hw.ll.getPosition());
        telemetry.addData("Mapping output", FirstCompHWMap.mapRange(1225,1625,0.27,0.6,hw.SL.getVelocity()));
        telemetry.addData("pid", hw.SR.getPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER));
        telemetry.addData("currentAverage", currentAverage);
        telemetry.addData("CurrentsList Size", intakeCurrents.size());
        telemetry.addData("innerintakepower", hw.II.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("outerintakepower", hw.OI.getCurrent(CurrentUnit.AMPS));
        //hw.autoAlign();

        LLResult lr = hw.limelight.getLatestResult();
        if(lr.isValid()){
            List<LLResultTypes.FiducialResult> fiducialResults =
                    lr.getFiducialResults();
            for (LLResultTypes.FiducialResult fr : fiducialResults) {
                telemetry.addData("Fiducial", "ID: %d, Family: %s, Area: %.2f, X: %.2f, Y: %.2f", fr.getFiducialId(), fr.getFamily(),fr.getTargetArea(),fr.getTargetXDegrees(), fr.getTargetYDegrees());
            }
        }
        telemetry.update();
    }
}