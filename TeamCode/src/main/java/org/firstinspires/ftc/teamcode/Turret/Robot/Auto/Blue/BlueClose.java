package org.firstinspires.ftc.teamcode.Turret.Robot.Auto.Blue;

import static org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Shooter.velocity;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.correctionTime;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.finalGate;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.firstGate;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.gateHeading;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.gateX;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.gateY;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.intakeTime;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.shootTime;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.xOpen;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.yOpen;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Turret.Robot.Globals;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Feeder;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Hood;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.IntakeSensor;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Turret;
import org.firstinspires.ftc.teamcode.Turret.Robot.TeleOp.hardwareMAP;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;


import dev.nextftc.core.commands.Command;
import dev.nextftc.core.commands.delays.Delay;
import dev.nextftc.core.commands.delays.WaitUntil;
import dev.nextftc.core.commands.groups.ParallelGroup;
import dev.nextftc.core.commands.groups.SequentialGroup;
import dev.nextftc.core.commands.utility.InstantCommand;
import dev.nextftc.core.components.SubsystemComponent;
import dev.nextftc.extensions.pedro.FollowPath;
import dev.nextftc.extensions.pedro.PedroComponent;
import dev.nextftc.ftc.NextFTCOpMode;

@Config
@Autonomous(name = "Blue Close")
public class BlueClose extends NextFTCOpMode {
    public BlueClose() {
        addComponents(
                new SubsystemComponent(Intake.INSTANCE, Feeder.INSTANCE, Turret.INSTANCE, Hood.INSTANCE , Shooter.INSTANCE, IntakeSensor.INSTANCE),
                new PedroComponent(Constants::createFollower)
        );
    }
    hardwareMAP hw = new hardwareMAP();

    ElapsedTime clock = new ElapsedTime();

    //POSES
    private final Pose startPose = new Pose(16.5, 112, Math.toRadians(180));
    private final Pose scorePose = new Pose(49.000, 78.000, Math.toRadians(180));
    private final Pose scorePoseStack1 = new Pose(50.000, 86.000);
    private final Pose scorePoseFinal = new Pose(52, 100.000);
    private final Pose stack1pos = new Pose(22.000, 82.500);
    private final Pose stack2pos = new Pose(24.000, 56);
    private final Pose stack3pos = new Pose(22.000, 36);
    private final Pose gatePos = new Pose(gateX, gateY);
    private final Pose gateOpen = new Pose(xOpen, yOpen);

    //CONTROL POINTS
    private final Pose cStack2 = new Pose(50, 58.2);
    private final Pose cFinalGate = new Pose(39, 64);
    private final Pose c1Stack3 = new Pose(54.38, 23.76);
    private final Pose c2Stack3 = new Pose(38.93, 37.66);
    private final Pose c1Gate = new Pose(gateX, yOpen);

    public static double blueAutoVelo = 1060;

    //PATHS
    private Path shootPre, intake1,
            intake2, intake3, shoot1,
            shoot2, shoot3, toGate,
            openGate, gateShoot, gateShootFinal;

    //COMMANDS
    public Command intake(Path path){
        return new SequentialGroup(
                new ParallelGroup(
                        new InstantCommand(()-> Feeder.mode = Feeder.feederMode.CLOSED),
                        new InstantCommand(()-> Intake.mode = Intake.intakeMode.ON)
                ),
                new FollowPath(path).raceWith(new WaitUntil(IntakeSensor.INSTANCE::intakeFull))
        );
    }
    public Command shoot(Path path){
        return new SequentialGroup(
                new FollowPath(path),
                new InstantCommand(()-> Intake.mode = Intake.intakeMode.OFF),
                new Delay(.05),
                new InstantCommand(()-> Feeder.mode = Feeder.feederMode.OPEN),
                new InstantCommand(new WaitUntil(Shooter.INSTANCE::correctSpeed)),
                new Delay(correctionTime),
                new InstantCommand(()-> Intake.mode = Intake.intakeMode.ON),
                new Delay(shootTime).raceWith(new WaitUntil(IntakeSensor.INSTANCE::doneShooting))
        );
    }
    public Command gate(Path p1, Path p2, double t){
        return new SequentialGroup(
                new ParallelGroup(
                        new FollowPath(p1),
                        new InstantCommand(()-> Feeder.mode = Feeder.feederMode.CLOSED)
                ),
                new FollowPath(p2, true),
                new WaitUntil(() -> clock.seconds() > t).raceWith(new WaitUntil(IntakeSensor.INSTANCE::intakeFull))
        );
    }
    public Command enableShoot(){
        return new SequentialGroup(
                new InstantCommand(() -> Turret.mode = Turret.TurretMode.TRACKING),
                new InstantCommand(()-> Hood.mode = Hood.hoodMode.UP),
                new InstantCommand(() -> Shooter.mode = Shooter.ShooterMode.ON),
                new InstantCommand(() -> velocity = blueAutoVelo)
        );
    }

    @Override
    public void onInit() {
        hw.init(hardwareMap, telemetry);
        hw.follower = Constants.createFollower(hardwareMap);
        hw.follower.setStartingPose(startPose == null ? new Pose() : startPose);
        hw.follower.update();

        Feeder.mode = Feeder.feederMode.CLOSED;
        Intake.mode = Intake.intakeMode.OFF;
        Hood.mode = Hood.hoodMode.DOWN;
        Shooter.mode = Shooter.ShooterMode.OFF;
        Turret.mode = Turret.TurretMode.OFF;
        Globals.alliance = Globals.Alliance.blue;
        buildPaths();
    }
    @Override
    public void onUpdate(){
//        Shooter.setVeloAgain();
        Turret.refreshTurretAngle();
//        Hood.refreshHood();
        Intake.refreshIntake();
        telemetry.addData("mode", Hood.mode.toString());
        telemetry.addData("hood pos left", Hood.hl.getPosition());
        telemetry.addData("hood pos right", Hood.hr.getPosition());
        telemetry.update();
    }
    @Override
    public void onStartButtonPressed() {
        new SequentialGroup(
                new InstantCommand(() -> clock.reset()),
                enableShoot(),
                //preloads
                shoot(shootPre),
                //stack2
                intake(intake2),
                shoot(shoot2),
                //gate1
                gate(toGate, openGate, firstGate),
                shoot(gateShoot),
                //gate2
                gate(toGate, openGate, finalGate),
                shoot(gateShootFinal),
                //stack1
                intake(intake1),
                shoot(shoot1),
                //stack3
                intake(intake3),
                shoot(shoot3)
        ).schedule();
    }
    @Override
    public void onStop(){
        Shooter.mode = Shooter.ShooterMode.OFF;
        Turret.mode = Turret.TurretMode.OFF;
        Intake.mode = Intake.intakeMode.OFF;
        Hood.mode = Hood.hoodMode.DOWN;

        Globals.transferPose = PedroComponent.follower().getPose();
    }

    public void buildPaths() {
        shootPre = new Path(new BezierLine(startPose, new Pose(54,82)));
            shootPre.setConstantHeadingInterpolation(Math.toRadians(180));
        intake2 = new Path( new BezierCurve(scorePose, cStack2, stack2pos));
            intake2.setConstantHeadingInterpolation(Math.toRadians(180));
        shoot2 = new Path(new BezierLine(stack2pos, scorePose));
            shoot2.setConstantHeadingInterpolation(Math.toRadians(180));
        toGate = new Path(new BezierLine(scorePose, gatePos));
            toGate.setConstantHeadingInterpolation(Math.toRadians(180));
        openGate = new Path(new BezierCurve(gatePos, c1Gate, gateOpen));
            openGate.setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(gateHeading));
        gateShoot = new Path(new BezierLine(gatePos, scorePose));
            gateShoot.setLinearHeadingInterpolation(Math.toRadians(gateHeading), Math.toRadians(180));
        gateShootFinal = new Path(new BezierCurve(gatePos, cFinalGate, scorePoseStack1));
            gateShootFinal.setLinearHeadingInterpolation(Math.toRadians(gateHeading), Math.toRadians(180));
        intake1 = new Path(new BezierLine(scorePoseStack1, stack1pos));
            intake1.setConstantHeadingInterpolation(Math.toRadians(180));
        shoot1 = new Path(new BezierLine(stack1pos, scorePose));
            shoot1.setConstantHeadingInterpolation(Math.toRadians(180));
        intake3 = new Path(new BezierCurve(scorePose, c1Stack3, c2Stack3, stack3pos));
            intake3.setConstantHeadingInterpolation(Math.toRadians(180));
        shoot3 = new Path(new BezierLine(stack3pos, scorePoseFinal));
            shoot3.setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(135));
    }
}