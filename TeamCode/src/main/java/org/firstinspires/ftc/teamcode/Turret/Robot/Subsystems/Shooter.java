package org.firstinspires.ftc.teamcode.Turret.Robot.Subsystems;

import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.blueGoal;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.blueGoalFar;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.redGoal;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.redGoalFar;
import static org.firstinspires.ftc.teamcode.Turret.Robot.Variables.Variables.tickToVelo;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.math.MathFunctions;
import com.pedropathing.math.Vector;

import org.firstinspires.ftc.teamcode.Turret.Robot.Globals;

import dev.nextftc.core.subsystems.Subsystem;
import dev.nextftc.extensions.pedro.PedroComponent;
import dev.nextftc.hardware.controllable.MotorGroup;
import dev.nextftc.hardware.impl.MotorEx;

@Config
public class Shooter implements Subsystem {
    public static final Shooter INSTANCE = new Shooter();
    private Shooter() {}
    private final MotorEx sl = new MotorEx("ls").reversed().floatMode();
    private final MotorEx sr = new MotorEx("rs").floatMode();
    public MotorGroup shooterGroup = new MotorGroup(sr, sl);
    public static double velocity = 1200;
    public static double farIntercept = 800;
    public static double closeIntercept = 760;
    public static boolean correctFlywheel = false;
    public enum ShooterMode{
        OFF,
        ON
    }
    public static ShooterMode mode = ShooterMode.OFF;
    public static double kP = 0.015;
    public static double kV = 0.00042;
    public static double kS = 0.015;

    @Override
    public void periodic() {
        switch (mode){
            case OFF:
                shooterGroup.setPower(0);
                break;
            case ON:
                double flywheelTarget = velocity;
                double currentVelocity = shooterGroup.getVelocity();
                double power = ((kP*(flywheelTarget-currentVelocity))+(kV*flywheelTarget)+(kS*Math.signum(flywheelTarget)));
                shooterGroup.setPower(power);

                break;
        }
    }
    public static void setVeloAgain(){
        double xCord = PedroComponent.follower().getPose().getX();
        double yCord = PedroComponent.follower().getPose().getY();

        double distance = PedroComponent.follower().getPose().distanceFrom((Globals.alliance == Globals.Alliance.red? redGoal: blueGoal)) * .0254;

        if ((yCord < 30) && (xCord > 40) && (xCord < 100)){
            velocity = ((206.33132*distance) + farIntercept);
        }
        else if ((Math.abs((xCord -72))+60) < yCord) {
            velocity = (closeIntercept + (232.9153126*Math.pow(distance,0.92)));//(closeIntercept +(0.009*(Math.pow(2.71828,(distance*5)))));
        }
        else {
            velocity = 1300;
        }
    }
    public static void getVeloCompSpeed(){
        double distance = PedroComponent.follower().getPose().distanceFrom((Globals.alliance == Globals.Alliance.red? redGoal: blueGoal)) * .0254;
        Vector vGoal = new Vector(
                (closeIntercept + (232.9153126*Math.pow(distance,0.92)))*tickToVelo,
                Math.toRadians(Turret.findTurretAngleGoal(
                        PedroComponent.follower().getPose(),
                        (Globals.alliance == Globals.Alliance.red? redGoalFar: blueGoalFar))
                )
        );
        Vector vRobot = new Vector(
                PedroComponent.follower().getVelocity().getMagnitude(),
                PedroComponent.follower().getVelocity().getTheta()
        );
        Vector vBall = vGoal.minus(vRobot);
        velocity = vBall.getMagnitude()/tickToVelo;
    }

    public boolean correctSpeed(){

        double currentVelo = Shooter.INSTANCE.shooterGroup.getVelocity();
        double targetVelo = velocity;

        boolean aboveRange = (targetVelo * .98) <= currentVelo;
        boolean belowRange = (targetVelo * 1.01) >= currentVelo;

        if (aboveRange && belowRange){
            correctFlywheel = true;
        }
        else {
            correctFlywheel = false;
        }
        return correctFlywheel;
    }
//    public static void veloCompTwoPleaseWork(){
//        // all units in inches
//
//        // variables
//        double h = 48;
//        double g = -386.2205;
//        double x0 = PedroComponent.follower().getPose().getX();
//        double y0 = PedroComponent.follower().getPose().getY();
//        double d = PedroComponent.follower().getPose().distanceFrom((Globals.alliance == Globals.Alliance.red? redGoal: blueGoal));
//        double scoreAngle = Math.toRadians(50);
//        double maxAngle = 1;
//        double minAngle = 0;
//
//        // initial hood angle
//        double hoodAngle = MathFunctions.clamp(Math.atan((2 * h / d) - Math.atan(scoreAngle)), maxAngle, minAngle);
//
//        // initial calculated ball velocity
//        double flywheelSpeed = Math.sqrt((g*d*d)/(2*Math.pow(Math.cos(hoodAngle),2)*((d*Math.tan(hoodAngle))-h)));
//
//
//    }
}