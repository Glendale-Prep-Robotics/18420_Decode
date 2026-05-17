package org.firstinspires.ftc.teamcode.Turret.Robot.TeleOp;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import dev.nextftc.ftc.NextFTCOpMode;
import dev.nextftc.hardware.controllable.MotorGroup;
import dev.nextftc.hardware.impl.MotorEx;

@Disabled
@Config
@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "FlywheelExample", group = "TeleOp")
public class FlywheelExample extends NextFTCOpMode {
    private final MotorEx flywheelMotorLeft = new MotorEx("ls").reversed();
    private final MotorEx flywheelMotorRight = new MotorEx("rs");
    TelemetryManager telemetryM;
    private final MotorGroup shooterGroup = new MotorGroup(flywheelMotorRight, flywheelMotorLeft);
//    private ControlSystem controller;
    private double target = 0;
    @Override
    public void onInit() {
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        telemetryM = PanelsTelemetry.INSTANCE.getTelemetry();
//        flywheelMotorLeft = hardwareMap.get(DcMotorEx.class, "ls");

//
//        controller = ControlSystem.builder()
//                .velPid(0.001, 0.0, 0.0)
//                .build();
//
//        controller.setGoal( new KineticState(0.0));
    }

    @Override
    public void onUpdate() { //1220 Close
        if (gamepad1.aWasPressed()) {
            target = 1500;
//            controller.setGoal(new KineticState(0.0, 2000.0));
        } else if (gamepad1.bWasPressed()) {
            target += 100;
//            controller.setGoal(new KineticState(0.0, 0.0));
        } else if (gamepad1.xWasPressed()) {
            target -= 100;
//            controller.setGoal(new KineticState(0.0, 1000.0));
        }
        else if (gamepad1.yWasPressed()){
            target = 0;
        }

//        flywheelMotor.setPower(controller.calculate(new KineticState(flywheelMotor.getCurrentPosition(), flywheelMotor.getVelocity())));

//        double currentVelocity = shooterGroup.getVelocity();
//        double power = kP*(target-currentVelocity)+kV*target+kS*Math.signum(target);
//        shooterGroup.setPower(power);
        telemetryM.debug("target", target);
        telemetryM.debug("velocity", shooterGroup.getVelocity());

        telemetry.addData("TARGET", target);
        telemetry.addData("VELOCITY", shooterGroup.getVelocity());

        telemetryM.update();
        telemetry.update();
    }
}