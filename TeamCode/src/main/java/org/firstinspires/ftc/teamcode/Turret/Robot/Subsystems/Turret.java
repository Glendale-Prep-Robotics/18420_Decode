package org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems;

import static org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems.Shooter.velocity;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.blueGoal;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.blueGoalFar;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.redGoal;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.redGoalFar;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.tickToVelo;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.geometry.Pose;
import com.pedropathing.math.Vector;

import org.firstinspires.ftc.teamcode.Turret.Robot.Globals;

import dev.nextftc.core.subsystems.Subsystem;
import dev.nextftc.extensions.pedro.PedroComponent;
import dev.nextftc.hardware.impl.ServoEx;

@Config
public class Turret implements Subsystem {
    public  static double targetLeft;
    public  static double targetRight;

    public static final Turret INSTANCE = new Turret();
    private Turret(){}
    public static ServoEx lt = new ServoEx("lt",0.001);
    public static ServoEx rt = new ServoEx("rt",0.001); //reverse

    public static double turretConstant = 160;
    public static double manualOffset = 0;
    public static double noTrackingAngle = 0;
    public static double trackingAngle = 0;

    public enum TurretMode{
        OFF,
        TRACKING,
        PARK,
        INIT
    }
    public static Turret.TurretMode mode = Turret.TurretMode.INIT;

    @Override
    public void periodic(){
        double targetAngle = 0;
        switch (mode){
            case OFF:
                targetAngle = noTrackingAngle;
                break;
            case TRACKING:
                targetAngle = trackingAngle;
                break;
            case PARK:
                targetAngle = 90;
                break;
            case INIT:
                break;
        }
        targetLeft = mapRange(-turretConstant, turretConstant, 0.0,1.0, (targetAngle+manualOffset));
        targetRight = mapRange(turretConstant, -turretConstant, 0.0,1.0, (targetAngle+manualOffset));

        lt.setPosition(targetLeft);
        rt.setPosition(targetRight);
    }
    public static void refreshTurretAngle(){

        double xCoord = PedroComponent.follower().getPose().getX();
        double yCoord = PedroComponent.follower().getPose().getY();

        if ((yCoord < 30) && (xCoord > 40) && (xCoord < 100)){
            trackingAngle = findTurretAngleGoal(PedroComponent.follower().getPose(),
                    (Globals.alliance == Globals.Alliance.red? redGoalFar: blueGoalFar));
        }
        else {
            trackingAngle = findTurretAngleGoal(PedroComponent.follower().getPose(),
                    (Globals.alliance == Globals.Alliance.red? redGoal: blueGoal));
        }
    }
    public static void setFixedAngle(double angle){
        trackingAngle = angle;
    }

    public static void getVeloCompAngle(){
        Vector vGoal = new Vector(
                velocity*tickToVelo,
                Math.toRadians(findTurretAngleGoal(
                        PedroComponent.follower().getPose(),
                        (Globals.alliance == Globals.Alliance.red? redGoalFar: blueGoalFar)
            ))
        );
        Vector vRobot = new Vector(
                PedroComponent.follower().getVelocity().getMagnitude(),
                PedroComponent.follower().getVelocity().getTheta()
        );
        Vector vBall = vGoal.minus(vRobot);
        trackingAngle = Math.toDegrees(vBall.getTheta());
    }

    public static double mapRange(double a1, double a2, double b1, double b2, double s){ //0,1,-180,180, 160
        return b1 + ((s - a1)*(b2 - b1))/(a2 - a1);
    }
    public static double findTurretAngleGoal(Pose robotPosition, Pose goalPosition){
        double correctedYaw;
        double correctedTheta;
        double d = 3;

        double robotX = robotPosition.getPose().getX();
        double robotY = robotPosition.getPose().getY();
        double robotYaw = robotPosition.getHeading();

        double goalX = goalPosition.getPose().getX();
        double goalY = goalPosition.getPose().getY();

        if (robotYaw > Math.toRadians(180)){
            correctedYaw = robotYaw - Math.toRadians(360);
        }
        else {
            correctedYaw = robotYaw;
        }

        double newX = robotX - d * Math.cos(correctedYaw);
        double newY = robotY - d * Math.sin(correctedYaw);

        double a = Math.atan2(goalY - newY, goalX - newX);

        double theta = a-correctedYaw; //turretAngle

        if (Math.toDegrees(theta) > 180){
            correctedTheta = Math.toDegrees(theta) - 360;
        }
        else {
            correctedTheta = Math.toDegrees(theta);
        }
        return correctedTheta;
    }
}