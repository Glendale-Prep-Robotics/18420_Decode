package org.firstinspires.ftc.teamcode.Turret.Robot.TeleOp;

import static org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Shooter.closeIntercept;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Shooter.farIntercept;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Turret.manualOffset;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.blueGoal;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.blueGoalFar;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.blueX;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.blueXFar;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.blueY;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.blueYFar;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.redGoal;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.redGoalFar;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.redX;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.redXFar;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.redY;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.redYFar;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Turret.Robot.Globals;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Feeder;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.FlywheelLight;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Hood;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.IntakeSensor;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Lights;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Turret;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

import dev.nextftc.bindings.BindingManager;
import dev.nextftc.bindings.Button;
import dev.nextftc.core.components.BindingsComponent;
import dev.nextftc.core.components.SubsystemComponent;
import dev.nextftc.extensions.pedro.PedroComponent;
import dev.nextftc.ftc.NextFTCOpMode;
import dev.nextftc.ftc.components.BulkReadComponent;

import static dev.nextftc.bindings.Bindings.*;

@Config
@Disabled
@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "Drive Control: Safe", group = "TeleOp")
public class TeleOpSafe extends NextFTCOpMode {
    public TeleOpSafe(){
        addComponents(
                new SubsystemComponent(Feeder.INSTANCE,
                        Hood.INSTANCE, Intake.INSTANCE,
                        Turret.INSTANCE, Shooter.INSTANCE,
                        FlywheelLight.INSTANCE, IntakeSensor.INSTANCE,
                        Lights.INSTANCE),
                new PedroComponent(Constants::createFollower),
                BulkReadComponent.INSTANCE,
                BindingsComponent.INSTANCE);
    }
    public ElapsedTime clock = new ElapsedTime();
    public ElapsedTime loopTime = new ElapsedTime();
    boolean autoAim = true;
    boolean centric = true;
    double slowModeMultiplier = .5;
    Button gamepad2_leftBumper = button(() -> gamepad1.left_bumper);
    Button gamepad2_rightBumper = button(() -> gamepad1.right_bumper);
    Button gamepad2_rightTrigger = button(() -> gamepad1.right_trigger > .2);
    Button gamepad2_leftTrigger = button(() -> gamepad1.left_trigger > .2);
    Button gamepad1_x = button(()->gamepad2.x);

    @Override
    public void onInit() { //init
        Lights.mode = Lights.lightMode.ON;
        FlywheelLight.mode = FlywheelLight.flywheelLightMode.ON;
        IntakeSensor.mode = IntakeSensor.intakeLightMode.ON;

        Globals.alliance = Globals.Alliance.red;

        PedroComponent.follower().setStartingPose(Globals.transferPose);
        PedroComponent.follower().update();
    }
    //    @Override
    public void onWaitForStart(){ //init loop
        Lights.refreshLights();
        FlywheelLight.refreshFlywheelLights();
    }
    @Override
    public void onStartButtonPressed(){ //start
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        PedroComponent.follower().startTeleOpDrive(true);
        gamepad2_leftBumper
                .whenTrue(() -> Hood.mode = Hood.hoodMode.UP)
                .whenTrue(() -> Feeder.mode = Feeder.feederMode.OPEN)
                .whenFalse(() -> Hood.mode = Hood.hoodMode.DOWN)
                .whenFalse(() -> Feeder.mode = Feeder.feederMode.CLOSED)
                .whenFalse(() -> Turret.mode = Turret.TurretMode.OFF);

        gamepad2_rightTrigger
                .whenBecomesTrue(()-> Intake.mode = Intake.intakeMode.OUT)
                .whenBecomesFalse(()-> Intake.mode = Intake.intakeMode.OFF);

        gamepad2_leftTrigger
                .whenBecomesTrue(()-> Intake.mode = Intake.intakeMode.ON)
                .whenBecomesFalse(()-> Intake.mode = Intake.intakeMode.OFF);

        gamepad2_rightBumper
                .toggleOnBecomesTrue()
                .whenBecomesTrue(()-> Shooter.mode = Shooter.ShooterMode.ON)
                .whenBecomesFalse(()-> Shooter.mode = Shooter.ShooterMode.OFF);

        gamepad1_x
                .toggleOnBecomesTrue()
                .whenBecomesTrue(()-> Globals.alliance = Globals.Alliance.blue)
                .whenBecomesFalse(()-> Globals.alliance = Globals.Alliance.red);

        Feeder.mode = Feeder.feederMode.OPEN;
        Hood.mode = Hood.hoodMode.DOWN;
        Lights.mode = Lights.lightMode.ON;
        FlywheelLight.mode = FlywheelLight.flywheelLightMode.ON;
        Shooter.mode = Shooter.ShooterMode.OFF;
        Turret.mode = Turret.TurretMode.OFF;

        clock.reset();
        loopTime.reset();
    }

    @Override
    public void onUpdate() { //loop
        double lastLoopTime = loopTime.milliseconds();
        loopTime.reset();
        telemetry.addData("loop time", lastLoopTime);

        PedroComponent.follower().update();
        BindingManager.update();
        Shooter.setVeloAgain();
        Intake.refreshIntake();
        Hood.refreshHood();
        Lights.refreshLights();
        FlywheelLight.refreshFlywheelLights();
        Turret.refreshTurretAngle();

        //reset goal positions for dash
        redGoal = new Pose(redX, redY);
        redGoalFar = new Pose(redXFar, redYFar);

        blueGoal = new Pose(blueX, blueY);
        blueGoalFar = new Pose(blueXFar, blueYFar);


        if (Globals.alliance == Globals.Alliance.red){
            if (gamepad2.y){
                PedroComponent.follower().setPose(new Pose(56.5,56.5,Math.toRadians(180)));
            }
            if (gamepad2.dpad_down){
                PedroComponent.follower().setPose(PedroComponent.follower().getPose().setHeading(Math.toRadians(180)));
            }
            if (gamepad2.dpad_up){
                PedroComponent.follower().setPose(PedroComponent.follower().getPose().setHeading(Math.toRadians(0)));
            }
            if (gamepad2.dpad_left){
                PedroComponent.follower().setPose(PedroComponent.follower().getPose().setHeading(Math.toRadians(90)));
            }
            if (gamepad2.dpad_right){
                PedroComponent.follower().setPose(PedroComponent.follower().getPose().setHeading(Math.toRadians(270)));
            }
        } else {
            if (gamepad2.y){
                PedroComponent.follower().setPose(new Pose(135.5,8.5,Math.toRadians(0)));
            }
            if (gamepad2.dpad_down){
                PedroComponent.follower().setPose(PedroComponent.follower().getPose().setHeading(Math.toRadians(0)));
            }
            if (gamepad2.dpad_up){
                PedroComponent.follower().setPose(PedroComponent.follower().getPose().setHeading(Math.toRadians(180)));
            }
            if (gamepad2.dpad_left){
                PedroComponent.follower().setPose(PedroComponent.follower().getPose().setHeading(Math.toRadians(270)));
            }
            if (gamepad2.dpad_right){
                PedroComponent.follower().setPose(PedroComponent.follower().getPose().setHeading(Math.toRadians(90)));
            }
        }

        if (gamepad2.a) {
            if (!gamepad2.right_bumper) {
                PedroComponent.follower().setTeleOpDrive(
                        -gamepad1.left_stick_y * .75,
                        -gamepad1.left_stick_x * .75,
                        -gamepad1.right_stick_x * .75,
                        centric);
            } else {
                PedroComponent.follower().setTeleOpDrive(
                        -gamepad1.left_stick_y * slowModeMultiplier,
                        -gamepad1.left_stick_x * slowModeMultiplier,
                        -gamepad1.right_stick_x * slowModeMultiplier,
                        centric);
            }
        }
        else{
            PedroComponent.follower().setTeleOpDrive(
                    -gamepad2.left_stick_y,
                    -gamepad2.left_stick_x,
                    -gamepad2.right_stick_x,
                    centric);
        }

        if (gamepad1.left_bumper && autoAim){
            Turret.mode = Turret.TurretMode.TRACKING;
        }

        if (gamepad2.dpad_up && clock.milliseconds() > 500){
            farIntercept += 20;
            closeIntercept += 20;
            clock.reset();
        }
        if (gamepad2.dpad_down && clock.milliseconds() > 500){
            farIntercept -= 20;
            closeIntercept -= 20;
            clock.reset();
        }
        if (gamepad2.dpad_left && clock.milliseconds() > 500){
            manualOffset += 4;
            clock.reset();
        }
        if (gamepad2.dpad_right && clock.milliseconds() > 500){
            manualOffset -= 4;
            clock.reset();
        }

//        if (gamepad2.x && clock.milliseconds() > 500){
//            autoAim = false;
//            clock.reset();
//        }
//        if (gamepad2.a && clock.milliseconds() > 500){
//            autoAim = true;
//            manualOffset = 0;
//            clock.reset();
//        }

//        telemetry.addData("loop time", lastLoopTime);
//        telemetry.addData("L1: ", IntakeLight.L1Voltage);
//        telemetry.addData("L2: ", IntakeLight.twoLeft.getVoltage());
//        telemetry.addData("L3: ", IntakeLight.threeLeft.getVoltage());

//        telemetry.addData("intake distance", IntakeLight.leftSensor.getDistance(DistanceUnit.CM));
//        telemetry.addData("intake distance 2", IntakeLight.rightSensor.getDistance(DistanceUnit.CM));

//        telemetry.addData("heading", Math.toDegrees(PedroComponent.follower().getPose().getHeading()));
//        telemetry.addData("flywheel target", velocity);
//        telemetry.addData("flywheel velo", Shooter.INSTANCE.shooterGroup.getVelocity());
//        telemetry.addData("y coord", PedroComponent.follower().getPose().getY());
//        telemetry.addData("x coord", PedroComponent.follower().getPose().getX());
////        telemetry.addData("distance",
////                PedroComponent.follower().getPose().distanceFrom((Globals.alliance == Globals.Alliance.red? redGoal: blueGoal))* .0254);
//        telemetry.addData("alliance", Globals.alliance.toString());
//        telemetry.addData("turret active", autoAim);
//
//
////        telemetry.addData("target turret pos left", targetLeft);
////        telemetry.addData("target turret pos right", targetRight);
////        telemetry.addData("actual turret pos left", lt.getPosition());
////        telemetry.addData("actual turret pos right", rt.getPosition());
//
//        telemetry.addData("angle", findTurretAngleGoal(PedroComponent.follower().getPose(),
//                (Globals.alliance == Globals.Alliance.red? redGoal: blueGoal)));
//
//        telemetry.addData("transfer Pos", Globals.transferPose.toString());
//        telemetry.addData("goal offset", manualOffset);
//
////        TelemetryPacket packet = new TelemetryPacket();
////        packet.fieldOverlay().setStroke("#3F51B5");
////        Drawing.drawRobot(packet.fieldOverlay(), new Pose2d(
////                PedroComponent.follower().getPose().getX(),
////                PedroComponent.follower().getPose().getY(),
////                PedroComponent.follower().getHeading()
////        ));
////        FtcDashboard.getInstance().sendTelemetryPacket(packet);

        telemetry.update();
    }

    @Override
    public void onStop(){
        BindingManager.reset();
        Globals.transferPose = PedroComponent.follower().getPose();
    }
}