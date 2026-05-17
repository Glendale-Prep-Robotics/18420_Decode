package org.firstinspires.ftc.teamcode.Turret.Robot.Auto.Blue;

import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.correctionTime;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.shootTime;

import com.pedropathing.geometry.BezierCurve;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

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

@Autonomous(name = "Blue Far")
public class BlueFar extends NextFTCOpMode {
    public BlueFar() {
        addComponents(
                new SubsystemComponent(Intake.INSTANCE, Feeder.INSTANCE, Turret.INSTANCE, Hood.INSTANCE , Shooter.INSTANCE, IntakeSensor.INSTANCE),
                new PedroComponent(Constants::createFollower)
        );
    }
    hardwareMAP hw = new hardwareMAP();

    //POSES
    private final Pose startPose = new Pose(54, 7, Math.toRadians(180));
    private final Pose shootingPose = new Pose(54, 8);//new Pose(45, 7);
    private final Pose stack3 = new Pose(14.5, 35.5);
    private final Pose beginWall = new Pose(11, 8);
    private final Pose endWall = new Pose(11,48);
    private final Pose finalPose = new Pose(58, 22);

    //CONTROL POINTS
    private final Pose cStack3 = new Pose(57, 40.5);

    //PATHS
    private Path preload, intake3, shoot3,
            toHP, intakeHP, shootWall, park;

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
                new Delay(correctionTime),
                new WaitUntil(()-> Shooter.INSTANCE.shooterGroup.getVelocity() >= 0.98*Shooter.velocity),
                new InstantCommand(()-> Intake.mode = Intake.intakeMode.ON),
                new Delay(shootTime)
        );
    }
    public Command wall(Path p1, Path p2){
        return new SequentialGroup(
                new ParallelGroup(
                        new InstantCommand(()-> Feeder.mode = Feeder.feederMode.CLOSED),
                        new FollowPath(p1)
                ),
                new FollowPath(p2).raceWith(new WaitUntil(IntakeSensor.INSTANCE::intakeFull))
        );
    }
    public Command enableShoot(){
        return new SequentialGroup(
                new InstantCommand(() -> Turret.mode = Turret.TurretMode.TRACKING),
                new InstantCommand(()-> Hood.mode = Hood.hoodMode.UP),
                new InstantCommand(() -> Shooter.mode = Shooter.ShooterMode.ON)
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
        Shooter.setVeloAgain();
        Turret.refreshTurretAngle();
        Hood.refreshHood();
        telemetry.addData("mode", Hood.mode.toString());
        telemetry.addData("hood pos left", Hood.hl.getPosition());
        telemetry.addData("hood pos right", Hood.hr.getPosition());
        telemetry.update();
    }
    @Override
    public void onStartButtonPressed() {
        new SequentialGroup(
                enableShoot(),
                //preload
                shoot(preload),
                //stack3
                intake(intake3),
                shoot(shoot3),
                //wall1
                wall(toHP, intakeHP),
                shoot(shootWall),
                //wall2
                wall(toHP, intakeHP),
                shoot(shootWall),
                //wall3
                wall(toHP, intakeHP),
                shoot(shootWall),
                //wall4
                wall(toHP, intakeHP),
                shoot(shootWall),
                //park
                wall(toHP, park)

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
        preload = new Path(new BezierLine(startPose, shootingPose));
            preload.setConstantHeadingInterpolation(Math.toRadians(180));
        intake3 = new Path(new BezierCurve(shootingPose, cStack3, stack3));
            intake3.setConstantHeadingInterpolation(Math.toRadians(180));
        shoot3 = new Path(new BezierLine(stack3, shootingPose));
            shoot3.setConstantHeadingInterpolation(Math.toRadians(180));
        toHP = new Path(new BezierLine(shootingPose,beginWall));
            toHP.setLinearHeadingInterpolation(Math.toRadians(180), Math.toRadians(150));
        intakeHP = new Path(new BezierLine(beginWall, endWall));
            intakeHP.setLinearHeadingInterpolation(Math.toRadians(150), Math.toRadians(130));
        shootWall = new Path(new BezierLine(endWall, shootingPose));
            shootWall.setLinearHeadingInterpolation(Math.toRadians(130), Math.toRadians(180));
        park = new Path (new BezierLine(shootingPose, finalPose));
            park.setConstantHeadingInterpolation(Math.toRadians(180));
    }
}