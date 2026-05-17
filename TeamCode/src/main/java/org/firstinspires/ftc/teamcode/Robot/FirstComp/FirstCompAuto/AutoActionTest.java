//package org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompAuto;
//
//import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.roadrunner.Pose2d;
//import com.acmerobotics.roadrunner.SequentialAction;
//import com.acmerobotics.roadrunner.SleepAction;
//import com.acmerobotics.roadrunner.ftc.Actions;
//import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
//import com.qualcomm.robotcore.eventloop.opmode.Disabled;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.util.ElapsedTime;
//
//
//// for commit
//
///*
//TODO METAL MASTERS AUTONOMOUS FOR DECODE 2025 - 2026
//- select two different autonomous modes by pressing dpad up or down
//- activate delay time with right bumper
//- dpad left or right to increase delay time
// */
//@Disabled
//@Config
//@Autonomous(name = "AutoActionTester!")
//public class AutoActionTest extends LinearOpMode {
//
//    private final ElapsedTime runtime = new ElapsedTime();
//    boolean shouldSleep = false;
//    public static int SLEEPY_TIME = 0;
//    int closeX = -48;
//    int closeY = -50;
//    int closeHeading = 45;
//    int farX = 63;
//    int farY = -14;
//    int farHeading = 180;
//    HardwareRobotTEST r;
//    @Override
//    public void runOpMode() throws InterruptedException {
//        r = new HardwareRobotTEST();
//        r.init(hardwareMap,telemetry,gamepad1);
//
//        while (opModeInInit()) {
//            double time = runtime.seconds();
//
//
//            //TODO add in the code that will look at the middle april tag and determine the green position
//            //greenPosition = r.LookforGreen(telemetry);
//        }
//        //START
//        telemetry.addData("Final Green Position", greenPosition);
//
//        Pose2d initialPose;
//
//        //initialPose = new Pose2d(closeX, closeY, Math.toRadians(closeHeading));
//        //initialPose = new Pose2d(farX, farY, Math.toRadians(farHeading));
//        initialPose = new Pose2d(0,0,0);
//
//        if (greenPosition == GreenPosition.LEFT){
//
//        }
//
//        r.setPose(initialPose);
//
//        Pose2d initialClosePose = new Pose2d(closeX, closeY, Math.toRadians(closeHeading));
//        Pose2d initialFarPose = new Pose2d(farX, farY, Math.toRadians(farHeading));
//        Pose2d initialDefaultPose = new Pose2d(0,0,0);
//
//
//        waitForStart();
//        if (isStopRequested()) return;
//
//        Actions.runBlocking(
//                new SequentialAction(
//                        r.setHoodUp(100),
//                        new SleepAction(5),
//                        r.setHoodDown(100),
//                        new SleepAction(2),
//                        r.spinUp(),
//                        r.setHoodUp(100),
//                        new SleepAction(5),
//                        r.setHoodDown(100),
//                        r.stopFlyWheel()
//                )
//        );
//
//
//
//
//    }
//}
