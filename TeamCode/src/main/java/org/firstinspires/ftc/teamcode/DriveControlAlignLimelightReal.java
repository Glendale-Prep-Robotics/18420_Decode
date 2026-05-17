//package org.firstinspires.ftc.teamcode;
//
//import static org.firstinspires.ftc.teamcode.RobotConstants.DESIRED_DISTANCE_TO_TARGET;
//import static org.firstinspires.ftc.teamcode.RobotConstants.DISTANCE_CONSTANT;
//import static org.firstinspires.ftc.teamcode.RobotConstants.kDist;
//import static org.firstinspires.ftc.teamcode.RobotConstants.kStrafe;
//import static org.firstinspires.ftc.teamcode.RobotConstants.kTurn;
//
//import com.acmerobotics.dashboard.FtcDashboard;
//import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
//import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
//import com.acmerobotics.roadrunner.Pose2d;
//import com.acmerobotics.roadrunner.PoseVelocity2d;
//import com.acmerobotics.roadrunner.Vector2d;
//import com.qualcomm.hardware.limelightvision.LLResultTypes;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//
//import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
//import org.firstinspires.ftc.teamcode.TeleOP.HardwareRobot;
//
//import java.util.List;
//
//@TeleOp
//public class DriveControlAlignLimelightReal extends OpMode {
//    HardwareRobot r = null;
//    Pose2d startPose = new Pose2d(0,0,0);
//    boolean targetFound = false;
//
//
//
//
//    @Override
//    public void init() {
//        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
//        r = new HardwareRobot();
//    }
//
//    @Override
//    public void loop() {
//        r.update();
//        //DRIVING
//        double drive, strafe, turn = 0;
//        if (gamepad1.a && r.foundAprilTag()) {
//
//
//
//            double distanceToTarget = r.lastResult.getTa()*DISTANCE_CONSTANT;
//            drive = (distanceToTarget - DESIRED_DISTANCE_TO_TARGET)*kDist;
//            strafe = kStrafe;
//            turn = kTurn*r.lastResult.getTx(); //keeps it centered
//        }
//        else {
//            drive = -gamepad1.left_stick_y;
//            strafe = -gamepad1.left_stick_x;
//            turn = -gamepad1.right_stick_x;
//        }
//
//        r.drive.setDrivePowers(new PoseVelocity2d(
//                new Vector2d(
//                        drive,
//                        strafe
//                ),
//                turn
//        ));
//
//
//        telemetry.addData("found tag?", r.foundAprilTag());
//        if(r.foundAprilTag()) {
//
//            List<LLResultTypes.FiducialResult> fiducialResults = r.lastResult.getFiducialResults();
//            for (LLResultTypes.FiducialResult fr : fiducialResults) {
//                telemetry.addData("Fiducial", "ID: %d, Family: %s, Area: %.2f, X: %.2f, Y: %.2f", fr.getFiducialId(), fr.getFamily(),fr.getTargetArea(),fr.getTargetXDegrees(), fr.getTargetYDegrees());
//            }
//        }
//
//        Pose3D limeLightPos = r.lastResult.getBotpose();
//        r.drive.updatePoseEstimate();
//
//        Pose2d pose = r.drive.localizer.getPose();
//        telemetry.addData("Limelight Botpose", limeLightPos.getPosition());
//        telemetry.addData("Limelight Yaw (Orientation)", limeLightPos.getOrientation());
//        telemetry.addData("x", pose.position.x);
//        telemetry.addData("y", pose.position.y);
//        telemetry.addData("heading (deg)", Math.toDegrees(pose.heading.toDouble()));
//        telemetry.update();
//
//
//
//        TelemetryPacket packet = new TelemetryPacket();
//        packet.fieldOverlay().setStroke("#3F51B5");
//        Drawing.drawRobot(packet.fieldOverlay(), pose);
//        FtcDashboard.getInstance().sendTelemetryPacket(packet);
//
//        r.update();
//        //TODO - What does the AprilTag output?  What is X, Y, and Yaw?  Tx, Ty, Ta, tL?
//        //X, Y are positions while yaw is orientation?  Absolute?
//        //Tx, Ty, Ta are relative positions to the april tag?
//
//    }
//}