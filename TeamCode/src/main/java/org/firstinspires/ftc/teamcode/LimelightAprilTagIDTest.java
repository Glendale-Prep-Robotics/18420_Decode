package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.LLStatus;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

import java.util.List;
@Disabled
@TeleOp(name = "LimelightAprilTagIDTest")
public class LimelightAprilTagIDTest extends LinearOpMode {

    private Limelight3A limelight;

    public enum GreenPosition {LEFT,MIDDLE,RIGHT};
    @Override
    public void runOpMode() throws InterruptedException
    {
        limelight = hardwareMap.get(Limelight3A.class, "limelight");

        telemetry.setMsTransmissionInterval(11);

        limelight.pipelineSwitch(8);

        GreenPosition greenPosition = GreenPosition.LEFT;


        /*
         * Starts polling for data.  If you neglect to call start(), getLatestResult() will return null.
         */
        limelight.start();

        telemetry.addData(">", "Robot Ready.  Press Play.");
        telemetry.update();
        while(opModeInInit()){
            LLStatus status = limelight.getStatus();

            LLResult result = limelight.getLatestResult();
            if (result.isValid()) {
                // Access general information
                Pose3D botpose = result.getBotpose();
                double captureLatency = result.getCaptureLatency();
                double targetingLatency = result.getTargetingLatency();
                double parseLatency = result.getParseLatency();

                // Access fiducial results
                List<LLResultTypes.FiducialResult> fiducialResults = result.getFiducialResults();
                for (LLResultTypes.FiducialResult fr : fiducialResults) {
                    telemetry.addData("Fiducial", "ID: %d, Family: %s, X: %.2f, Y: %.2f", fr.getFiducialId(), fr.getFamily(), fr.getTargetXDegrees(), fr.getTargetYDegrees());
                    if(fr.getFiducialId()== 21){
                        telemetry.addData("Sequence:", "Green Purple Purple");
                        greenPosition = GreenPosition.LEFT;
                    }
                    if(fr.getFiducialId()== 22){
                        telemetry.addData("Sequence:", "Purple Green Purple");
                        greenPosition = GreenPosition.MIDDLE;
                    }
                    if(fr.getFiducialId()== 23){
                        telemetry.addData("Sequence:", "Purple Purple Green");
                        greenPosition = GreenPosition.RIGHT;
                    }
                }

            } else {
                telemetry.addData("Limelight", "No data available");
            }

            telemetry.addData("Green Position:",greenPosition);

            telemetry.update();
        }
        waitForStart();

        while(opModeIsActive()){
            telemetry.addData("Green Position:",greenPosition);

            telemetry.update();
        }


        limelight.stop();
    }
}
