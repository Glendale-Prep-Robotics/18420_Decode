package org.firstinspires.ftc.teamcode.LimeLightTesting;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.PoseVelocity2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.LLStatus;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.teamcode.Drawing;
import org.firstinspires.ftc.teamcode.MecanumDrive;
import org.firstinspires.ftc.teamcode.TankDrive;
import org.firstinspires.ftc.teamcode.tuning.TuningOpModes;

import java.util.List;

@Disabled
@TeleOp(name="LimeLight Localization Test")
public class LocalizationTestLimeLight extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {

        int[] validIDs = {24};
        double meter_to_inch = 39.37008;

        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        Limelight3A limelight = null;
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        LLResult lastResult = null;

        telemetry.setMsTransmissionInterval(11);

        limelight.pipelineSwitch(8);

        /*
         * Starts polling for data.  If you neglect to call start(), getLatestResult() will return null.
         */
        limelight.start();

        telemetry.addData(">", "Robot Ready.  Press Play.");
        telemetry.update();

//        Pose2d botposeLL = new Pose2d(0,0,0);


        if (TuningOpModes.DRIVE_CLASS.equals(MecanumDrive.class)) {
            MecanumDrive drive = new MecanumDrive(hardwareMap, new Pose2d(0, 0, 0));
            Pose2d botPoseLL = new Pose2d(0,0,0);

            waitForStart();

            while (opModeIsActive()) {
                drive.setDrivePowers(new PoseVelocity2d(
                        new Vector2d(
                                -gamepad1.left_stick_y,
                                -gamepad1.left_stick_x
                        ),
                        -gamepad1.right_stick_x
                ));

                LLStatus status = limelight.getStatus();
                telemetry.addData("Name", "%s",
                        status.getName());
                telemetry.addData("LL", "Temp: %.1fC, CPU: %.1f%%, FPS: %d",
                        status.getTemp(), status.getCpu(),(int)status.getFps());
                telemetry.addData("Pipeline", "Index: %d, Type: %s",
                        status.getPipelineIndex(), status.getPipelineType());

                LLResult result = limelight.getLatestResult();

//                double robotYaw = drive.localizer.getPose().heading.toDouble();
//                limelight.updateRobotOrientation(robotYaw);

                if (result.isValid()) {
                    Pose3D botpose = result.getBotpose();

                    double x = botpose.getPosition().x * meter_to_inch;
                    double y = botpose.getPosition().y * meter_to_inch;
                    double yaw = botpose.getOrientation().getYaw(AngleUnit.RADIANS);
//                    Pose3D botposeMegaTag2 = result.getBotpose_MT2();
                    genericLimelightTelemetry(result); //got angry at the number of lines this required, so I put it in a method.
                    botPoseLL = new Pose2d(x,y,yaw);
                    if(gamepad1.b) {
                        drive.localizer.setPose(botPoseLL);
                    }

                    telemetry.addData("Botpose", botpose.toString());
                    telemetry.addData("BotPoseLL", botPoseLL.toString());
                    telemetry.addData("MT1 Location", "(" + x + ", " + y + ")");

                } else {
                    telemetry.addData("Limelight", "No data available");
                }

                //telemetry.update();

                drive.updatePoseEstimate();

                Pose2d pose = drive.localizer.getPose();

                telemetry.addData("x", pose.position.x);
                telemetry.addData("y", pose.position.y);
                telemetry.addData("heading (deg)", Math.toDegrees(pose.heading.toDouble()));
                telemetry.update();

                TelemetryPacket packet = new TelemetryPacket();
                packet.fieldOverlay().setStroke("#3F51B5");
                Drawing.drawRobot(packet.fieldOverlay(), pose);
                FtcDashboard.getInstance().sendTelemetryPacket(packet);
            }
        } else if (TuningOpModes.DRIVE_CLASS.equals(TankDrive.class)) {
            TankDrive drive = new TankDrive(hardwareMap, new Pose2d(0, 0, 0));

            waitForStart();

            while (opModeIsActive()) {
                drive.setDrivePowers(new PoseVelocity2d(
                        new Vector2d(
                                -gamepad1.left_stick_y,
                                0.0
                        ),
                        -gamepad1.right_stick_x
                ));

                drive.updatePoseEstimate();

                Pose2d pose = drive.localizer.getPose();
                telemetry.addData("x", pose.position.x);
                telemetry.addData("y", pose.position.y);
                telemetry.addData("heading (deg)", Math.toDegrees(pose.heading.toDouble()));
                telemetry.update();

                TelemetryPacket packet = new TelemetryPacket();
                packet.fieldOverlay().setStroke("#3F51B5");
                Drawing.drawRobot(packet.fieldOverlay(), pose);
                FtcDashboard.getInstance().sendTelemetryPacket(packet);
            }
        } else {
            throw new RuntimeException();
        }
    }

    public void genericLimelightTelemetry(LLResult result){
        double captureLatency = result.getCaptureLatency();
        double targetingLatency = result.getTargetingLatency();
        double parseLatency = result.getParseLatency();
        telemetry.addData("LL Latency", captureLatency + targetingLatency);
        telemetry.addData("Parse Latency", parseLatency);
        telemetry.addData("PythonOutput", java.util.Arrays.toString(result.getPythonOutput()));

        telemetry.addData("tx", result.getTx());
        telemetry.addData("txnc", result.getTxNC());
        telemetry.addData("ty", result.getTy());
        telemetry.addData("tync", result.getTyNC());



        // Access barcode results
        List<LLResultTypes.BarcodeResult> barcodeResults = result.getBarcodeResults();
        for (LLResultTypes.BarcodeResult br : barcodeResults) {
            telemetry.addData("Barcode", "Data: %s", br.getData());
        }

        // Access classifier results
        List<LLResultTypes.ClassifierResult> classifierResults = result.getClassifierResults();
        for (LLResultTypes.ClassifierResult cr : classifierResults) {
            telemetry.addData("Classifier", "Class: %s, Confidence: %.2f", cr.getClassName(), cr.getConfidence());
        }

        // Access detector results
        List<LLResultTypes.DetectorResult> detectorResults = result.getDetectorResults();
        for (LLResultTypes.DetectorResult dr : detectorResults) {
            telemetry.addData("Detector", "Class: %s, Area: %.2f", dr.getClassName(), dr.getTargetArea());
        }

        // Access fiducial results
        List<LLResultTypes.FiducialResult> fiducialResults = result.getFiducialResults();
        for (LLResultTypes.FiducialResult fr : fiducialResults) {
            telemetry.addData("Fiducial", "ID: %d, Family: %s, X: %.2f, Y: %.2f", fr.getFiducialId(), fr.getFamily(), fr.getTargetXDegrees(), fr.getTargetYDegrees());
        }

        // Access color results
        List<LLResultTypes.ColorResult> colorResults = result.getColorResults();
        for (LLResultTypes.ColorResult cr : colorResults) {
            telemetry.addData("Color", "X: %.2f, Y: %.2f", cr.getTargetXDegrees(), cr.getTargetYDegrees());
        }
    }
}
