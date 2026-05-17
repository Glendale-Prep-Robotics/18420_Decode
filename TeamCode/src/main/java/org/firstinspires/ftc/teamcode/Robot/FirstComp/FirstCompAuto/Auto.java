package org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompAuto;

import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.ParallelAction;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.ProfileAccelConstraint;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.acmerobotics.roadrunner.TrajectoryActionBuilder;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompTeleOp.FirstCompHWMap;

/*
TODO METAL MASTERS AUTONOMOUS FOR DECODE 2025 - 2026
- select two different autonomous modes by pressing dpad up or down
- activate delay time with right bumper
- a to increase delay time and b to decrease delay time
- dpad left or right to choose color
- left bumper to choose sequence amount
 */

@Config
@Disabled
@Autonomous(name = "Auto")
public class Auto extends LinearOpMode {
    public enum AutoSelector {FAR,CLOSE}
    public enum ColorSelector {BLUE,RED}
    public enum SequenceSelector {GRAB1, GRAB2, GRAB3, GRABHP}
    public static ColorSelector teamColor = null;
    public static AutoSelector teamSide = null;
    public static ColorSelector colorSelector = ColorSelector.BLUE;
    public AutoSelector autoSelector = AutoSelector.CLOSE;
    public SequenceSelector sequenceSelector = SequenceSelector.GRAB2;


    public static double SELECTOR_DELAY_TIME = 0.4;
    private final ElapsedTime runtime = new ElapsedTime();

    boolean shouldSleep = false;
    public static int SLEEPY_TIME = 0;

    public static double intake_velocity = 40;
    public static double pathing_velocity = 70;

    public int grabCloseOffset;
    public static int redGrabCloseOffset = 6;
    public static int blueGrabCloseOffset = -4;

    public int grabFarOffset;
    public int redGrabFarOffset = 8;
    public int blueGrabFarOffset = -8;

    public int grabX1;
    public int grabFarRedX1 = 31;
    public int grabCloseRedX1 = 34;
    public int grabFarBlueX1 = 38;
    public int grabCloseBlueX1 = 42;

    public int grabX2;
    public int grabFarRedX2 = 7;
    public int grabCloseRedX2 = 10;
    public int grabFarBlueX2 = 15;
    public int grabCloseBlueX2 = 18;

    public int grabX3;
    public int grabCloseRedX3 = -13;
    public int grabFarRedX3 = -15;
    public int grabFarBlueX3 = -8;
    public int grabCloseBLueX3 = -5;

    public int startCloseX = -60;

    public int startFarX = 63;
    public int startFarHeading = 180;

    public int startCloseY;
    public int redStartCloseY = 40;
    public int blueStartCloseY = -40;

    public int startCloseHeading = 0;

    public int launchCloseY;
    public int redLaunchCloseY = 33;
    public int blueLaunchCloseY = -33; //changed from 24

    public int launchCloseHeading;
    public int redLaunchCloseHeading = 144;
    public int blueLaunchCloseHeading = 234;

    public int grabCloseTangent;
    public int redGrabCloseTangent = 315;
    public int blueGrabCloseTangent = 45;

    public int grabCloseY;
    public int redGrabCloseY = 22;
    public int blueGrabCloseY = -30;

    public int grabCloseHeading;
    public int redGrabCloseHeading = 90;
    public int blueGrabCloseHeading = 270;

    public int grabCloseFinalTangent;
    public int redGrabCloseFinalTangent = 270;
    public int blueFinalCloseFinalTangent = 90;

    public int completeGrabCloseY;
    public int redCompleteGrabCloseY = 53;
    public int blueCompleteGrabCloseY = -58; //pick up balls

    public int halfFinalGrabCloseY;
    public int redHalfFinalGrabCloseY = 15;
    public int blueHalfFinalGrabCloseY = -15;

    public int startFarY;
    public int redStartFarY = 14;
    public int blueStartFarY = -14;

    // adjust this heading by what you got
    public int launchFarHeading;
    public static int redLaunchFarHeading = 139;
    public static int blueLaunchFarHeading = 224;

    public int grabFarY;
    public int redGrabFarY = 24;
    public int blueGrabFarY = -24;

    public int grabFarHeading;
    public int redGrabFarHeading = 90;
    public int blueGrabFarHeading = 270;

    public int completeGrabFarY;
    public int redCompleteGrabFarY = 54;
    public int blueCompleteGrabFarY = -50;

    public int leaveGrabHeading;
    public int redLeaveGrabHeading = 270;
    public int blueLeaveGrabHeading = 90;

    public double launchFarX;
    public double blueLaunchFarX= -12;// what you got
    public double redLaunchFarX = -16;

    public int launchFarY;
    public int blueLaunchFarY = -12;//put what you got here
    public int redLaunchFarY = 16;//inverse of blue

    public int funnyFinalTan;
    public int blueFunnyFinalTan = 90;
    public int redFunnyFinalTan = 270;

    public int releaseBallsY;
    public int blueReleaseBallsY = -56;
    public int redReleaseBallsY = 56;

    public int releaseBallsHeading;
    public int blueReleaseBallsHeading = 270;
    public int redReleaseBallsHeading = 90;

    public int reverseBall;
    public int blueReverseBall = -50;
    public int redReverseBall = 45;

    public int releaseBallsX;
    public int blueReleaseBallsX = 1;
    public int redReleaseBallsX = -5;

    public double firstHeading1;
    public double redFirstHeading1 = 270;
    public double blueFirstHeading1 = 0;

    public double firstHeading2;
    public double redFirstHeading2 = 0;
    public double blueFirstHeading2= 270;

    FirstCompHWMap r;
    @Override
    public void runOpMode() throws InterruptedException {
        r = new FirstCompHWMap();
        r.init(hardwareMap, telemetry);

        while (opModeInInit()) {
            double time = runtime.seconds();
            telemetry.addLine("D-Pad up or down to select Auto");
            telemetry.addData("Auto Selector:", autoSelector);
            telemetry.addLine("toggle delay with right bumper");
            telemetry.addLine("press a to increase and b to decrease delay when delay toggle true");
            telemetry.addData("Delay Time:", SLEEPY_TIME);
            telemetry.addData("delay toggle:", shouldSleep);
            telemetry.addLine("D-Pad right or left to choose color, left bumper to choose sequence");
            telemetry.addData("Color Selector:", colorSelector);
            telemetry.addData("Sequence Selector", sequenceSelector);
            telemetry.update();

            if (((gamepad1.dpad_up) || (gamepad1.dpad_down)) && (time > SELECTOR_DELAY_TIME)) {
                if (autoSelector == AutoSelector.CLOSE) {
                    autoSelector = AutoSelector.FAR;
                } else {
                    autoSelector = AutoSelector.CLOSE;
                }
                runtime.reset();
            }
            if (((gamepad1.dpad_left) || (gamepad1.dpad_right)) && (time > SELECTOR_DELAY_TIME)) {
                if (colorSelector == ColorSelector.RED) {
                    colorSelector = ColorSelector.BLUE;
                } else {
                    colorSelector = ColorSelector.RED;
                }
                runtime.reset();
            }
            if ((gamepad1.left_bumper) && (time > SELECTOR_DELAY_TIME)) {
                if (sequenceSelector == SequenceSelector.GRAB1) {
                    sequenceSelector = SequenceSelector.GRAB2;
                } else if (sequenceSelector == SequenceSelector.GRAB2) {
                    sequenceSelector = SequenceSelector.GRAB3;
                } else if (sequenceSelector == SequenceSelector.GRAB3) {
                    sequenceSelector = SequenceSelector.GRABHP;
                } else {
                    sequenceSelector = SequenceSelector.GRAB1;
                }
                runtime.reset();
            }


            // delay code

            if ((gamepad1.right_bumper) && (time > SELECTOR_DELAY_TIME)) {
                if (shouldSleep) {
                    shouldSleep = false;
                    runtime.reset();
                } else {
                    shouldSleep = true;
                    runtime.reset();
                }
            }

            if ((gamepad1.b) && (time > SELECTOR_DELAY_TIME) && (shouldSleep) && (SLEEPY_TIME > 0)) {
                SLEEPY_TIME -= 1;
                runtime.reset();
            } else if ((gamepad1.a) && (time > SELECTOR_DELAY_TIME) && (shouldSleep) && (SLEEPY_TIME < 10)) {
                SLEEPY_TIME += 1;
                runtime.reset();
            }


            //TODO add in the code that will look at the middle april tag and determine the green position
//            greenPosition = r.lookForGreen(telemetry);
        }
//        telemetry.addData("Final Green Position", greenPosition);

        if (colorSelector == ColorSelector.BLUE) {
            startFarY = blueStartFarY;
            launchFarHeading = blueLaunchFarHeading;
            grabFarY = blueGrabFarY;
            grabFarHeading = blueGrabFarHeading;
            completeGrabFarY = blueCompleteGrabFarY;
            leaveGrabHeading = blueLeaveGrabHeading;
            startCloseY = blueStartCloseY;
            launchCloseY = blueLaunchCloseY;
            launchCloseHeading = blueLaunchCloseHeading;
            grabCloseTangent = blueGrabCloseTangent;
            grabCloseFinalTangent = blueFinalCloseFinalTangent;
            grabCloseY = blueGrabCloseY;
            grabCloseHeading = blueGrabCloseHeading;
            completeGrabCloseY = blueCompleteGrabCloseY;
            halfFinalGrabCloseY = blueHalfFinalGrabCloseY;
            launchFarY = blueLaunchFarY;
            funnyFinalTan = blueFunnyFinalTan;
            releaseBallsHeading = blueReleaseBallsHeading;
            releaseBallsY = blueReleaseBallsY;
            reverseBall = blueReverseBall;
            launchFarX = blueLaunchFarX;
            grabCloseOffset = blueGrabCloseOffset;
            grabFarOffset = blueGrabFarOffset;
            releaseBallsX = blueReleaseBallsX;
            firstHeading1 = blueFirstHeading1;
            firstHeading2 = blueFirstHeading2;
            if (autoSelector == AutoSelector.CLOSE) {
                grabX1 = grabCloseBlueX1;
                grabX2 = grabCloseBlueX2;
                grabX3 = grabCloseBLueX3;
            } else {
                grabX1 = grabFarBlueX1;
                grabX2 = grabFarBlueX2;
                grabX3 = grabFarBlueX3;
            }
        } else if (colorSelector == ColorSelector.RED) {
            startFarY = redStartFarY;
            launchFarHeading = redLaunchFarHeading;
            grabFarY = redGrabFarY;
            grabFarHeading = redGrabFarHeading;
            completeGrabFarY = redCompleteGrabFarY;
            leaveGrabHeading = redLeaveGrabHeading;
            startCloseY = redStartCloseY;
            launchCloseY = redLaunchCloseY;
            launchCloseHeading = redLaunchCloseHeading;
            grabCloseTangent = redGrabCloseTangent;
            grabCloseFinalTangent = redGrabCloseFinalTangent;
            grabCloseY = redGrabCloseY;
            grabCloseHeading = redGrabCloseHeading;
            completeGrabCloseY = redCompleteGrabCloseY;
            halfFinalGrabCloseY = redHalfFinalGrabCloseY;
            launchFarY = redLaunchFarY;
            funnyFinalTan = redFunnyFinalTan;
            releaseBallsY = redReleaseBallsY;
            releaseBallsHeading = redReleaseBallsHeading;
            reverseBall = redReverseBall;
            launchFarX = redLaunchFarX;
            grabCloseOffset = redGrabCloseOffset;
            grabFarOffset = redGrabFarOffset;
            releaseBallsX = redReleaseBallsX;
            firstHeading1 = redFirstHeading1;
            firstHeading2 = redFirstHeading2;
            if (autoSelector == AutoSelector.CLOSE) {
                grabX1 = grabCloseRedX1;
                grabX2 = grabCloseRedX2;
                grabX3 = grabCloseRedX3;
            } else {
                grabX1 = grabFarRedX1;
                grabX2 = grabFarRedX2;
                grabX3 = grabFarRedX3;
            }
        }

        Pose2d initialFar = new Pose2d(startFarX, startFarY, Math.toRadians(startFarHeading));
        Pose2d initialClose = new Pose2d(startCloseX, startCloseY, Math.toRadians(startCloseHeading));
        Pose2d initialNull = new Pose2d(0, 0, 0);

        if (autoSelector == AutoSelector.CLOSE) {
            r.drive.localizer.setPose(initialClose);
        } else if (autoSelector == AutoSelector.FAR) {
            r.drive.localizer.setPose(initialFar);
        } else {
            r.drive.localizer.setPose(initialNull);
        }

        /*
        action naming scheme
        first number - refers to entire path (0 = close path, 1 = far path)
        second number - refers to order in path
        third number - refers to order in repeated code
         */

       // close path unique stuff
        TrajectoryActionBuilder action0_0 = r.drive.actionBuilder(initialClose)
                .strafeToLinearHeading(new Vector2d(-34,launchCloseY), Math.toRadians(launchCloseHeading)) //x from 24
                .endTrajectory();
        TrajectoryActionBuilder action0_1 = action0_0.fresh()
                .setTangent(Math.toRadians(firstHeading1))
                .splineToLinearHeading(new Pose2d(grabX3, grabCloseY,Math.toRadians(grabCloseHeading)),Math.toRadians(firstHeading2),
                        new TranslationalVelConstraint(pathing_velocity), new ProfileAccelConstraint(-60, 80))
                .setTangent(Math.toRadians(270))
                .lineToY(completeGrabCloseY,
                        new TranslationalVelConstraint(intake_velocity), new ProfileAccelConstraint(-60, 60))
                .endTrajectory();
        TrajectoryActionBuilder action0_1_Extension = action0_1.fresh()
                .lineToY(reverseBall)
                .setTangent(Math.toRadians(0))
                .splineToLinearHeading(new Pose2d(releaseBallsX,releaseBallsY,Math.toRadians(releaseBallsHeading)),Math.toRadians(releaseBallsHeading),
                        new TranslationalVelConstraint(25), new ProfileAccelConstraint(-80, 80))
                .waitSeconds(.25)
                .endTrajectory();
        TrajectoryActionBuilder action0_2_0 = action0_1_Extension.fresh()
                .setTangent(Math.toRadians(grabCloseFinalTangent))
                .strafeToLinearHeading(new Vector2d(-34,launchCloseY),Math.toRadians(launchCloseHeading))//x from 24
                .endTrajectory();
        TrajectoryActionBuilder action0_3 = action0_2_0.fresh()
                .setTangent(Math.toRadians(grabCloseTangent))
                .splineToLinearHeading(new Pose2d(grabX2,grabCloseY,Math.toRadians(grabCloseHeading)),Math.toRadians(grabCloseHeading),
                        new TranslationalVelConstraint(pathing_velocity), new ProfileAccelConstraint(-60, 80))
                .lineToY(completeGrabCloseY + grabCloseOffset,
                        new TranslationalVelConstraint(intake_velocity), new ProfileAccelConstraint(-60, 60))
                .endTrajectory();
        TrajectoryActionBuilder action0_4_1 = action0_3.fresh()
                .setTangent(Math.toRadians(grabCloseFinalTangent))
                .splineToLinearHeading(new Pose2d(-34,launchCloseY,Math.toRadians(launchCloseHeading)),Math.toRadians(launchCloseHeading))//x from 24
                .endTrajectory();
        TrajectoryActionBuilder action0_5 = action0_4_1.fresh()
                .setTangent(Math.toRadians(grabCloseTangent))
                .splineToLinearHeading(new Pose2d(grabX1,grabCloseY,Math.toRadians(grabCloseHeading)),Math.toRadians(grabCloseHeading),
                        new TranslationalVelConstraint(pathing_velocity), new ProfileAccelConstraint(-60, 80)) //changed x3 to x1
                .lineToY(completeGrabCloseY + grabCloseOffset,
                        new TranslationalVelConstraint(intake_velocity), new ProfileAccelConstraint(-60, 60))
                .endTrajectory();
        TrajectoryActionBuilder action0_6_2 = action0_5.fresh()
                .setTangent(Math.toRadians(grabCloseFinalTangent))
                .splineToLinearHeading(new Pose2d(-34,launchCloseY, Math.toRadians(launchCloseHeading)), Math.toRadians(launchCloseHeading))//x from 24
                .endTrajectory();

        // far path unique stuff
        TrajectoryActionBuilder action1_0 = r.drive.actionBuilder(initialFar)
                .strafeToLinearHeading(new Vector2d(launchFarX, launchFarY),Math.toRadians(launchFarHeading))
                .endTrajectory();
        TrajectoryActionBuilder action1_1 = action1_0.fresh()
                .setTangent(Math.toRadians(0))
                .splineToLinearHeading(new Pose2d(grabX1,grabFarY,Math.toRadians(grabFarHeading)),Math.toRadians(grabFarHeading))
                .lineToY(completeGrabFarY + grabFarOffset,
                        new TranslationalVelConstraint(intake_velocity), new ProfileAccelConstraint(-60, 60))
                .endTrajectory();
        TrajectoryActionBuilder action1_2_0 = action1_1.fresh()
                .setTangent(Math.toRadians(leaveGrabHeading))
                .splineToLinearHeading(new Pose2d(launchFarX, launchFarY,Math.toRadians(launchFarHeading)),Math.toRadians(180))
                .endTrajectory();
        TrajectoryActionBuilder action1_3 = action1_2_0.fresh()
                .setTangent(Math.toRadians(0))
                .splineToLinearHeading(new Pose2d(grabX2,grabFarY,Math.toRadians(grabFarHeading)),Math.toRadians(grabFarHeading))
                .lineToY(completeGrabFarY + grabFarOffset,
                        new TranslationalVelConstraint(intake_velocity), new ProfileAccelConstraint(-60, 60))
                .endTrajectory();
        TrajectoryActionBuilder action1_4_1 = action1_3.fresh()
                .setTangent(Math.toRadians(leaveGrabHeading))
                .splineToLinearHeading(new Pose2d(launchFarX, launchFarY,Math.toRadians(launchFarHeading)),Math.toRadians(180))
                .endTrajectory();
        TrajectoryActionBuilder action1_5 = action1_4_1.fresh()
                .setTangent(Math.toRadians(0))
                .splineToLinearHeading(new Pose2d(grabX3,grabFarY,Math.toRadians(grabFarHeading)),Math.toRadians(grabFarHeading))
                .lineToY(completeGrabFarY,
                        new TranslationalVelConstraint(intake_velocity), new ProfileAccelConstraint(-60, 60))
                .endTrajectory();
        TrajectoryActionBuilder action1_6_2 = action1_5.fresh()
                .setTangent(Math.toRadians(leaveGrabHeading))
                .splineToLinearHeading(new Pose2d(launchFarX,launchFarY,Math.toRadians(launchFarHeading)),Math.toRadians(funnyFinalTan))
                .endTrajectory();

        TrajectoryActionBuilder action1_1_ALTERNATE = action1_0.fresh()
                .setTangent(Math.toRadians(330))
                .splineToLinearHeading(new Pose2d(47,20,Math.toRadians(90)),Math.toRadians(0))
                .strafeToConstantHeading(new Vector2d(47,50))
                .setTangent(Math.toRadians(90))
                .splineToLinearHeading(new Pose2d(66,66,Math.toRadians(60)),Math.toRadians(0))
                .endTrajectory();
        TrajectoryActionBuilder action1_2_0_ALTERNATE = action1_1_ALTERNATE.fresh()
                .setTangent(Math.toRadians(270))
                .splineToLinearHeading(new Pose2d(launchFarX,launchFarY,Math.toRadians(launchFarHeading)),Math.toRadians(160))
                .endTrajectory();


        TrajectoryActionBuilder action2_0;

        // this is really bad, so fix it
            if (autoSelector == AutoSelector.CLOSE) {
                if (colorSelector == ColorSelector.BLUE) {
                    if (sequenceSelector == SequenceSelector.GRAB1) {
                        action2_0 = action0_2_0.fresh()
                                .strafeToLinearHeading(new Vector2d(12,-40),Math.toRadians(270));
                    } else if (sequenceSelector == SequenceSelector.GRAB2) {
                        action2_0 = action0_4_1.fresh()
                                .strafeToLinearHeading(new Vector2d(12,-40),Math.toRadians(270));
                    } else {
                        action2_0 = action0_6_2.fresh()
                                .strafeToLinearHeading(new Vector2d(12, -40), Math.toRadians(270));
                    }
                } else {
                        if (sequenceSelector == SequenceSelector.GRAB1) {
                            action2_0 = action0_2_0.fresh()
                                    .strafeToLinearHeading(new Vector2d(12,40),Math.toRadians(90));
                        } else if (sequenceSelector == SequenceSelector.GRAB2) {
                            action2_0 = action0_4_1.fresh()
                                    .strafeToLinearHeading(new Vector2d(12,40),Math.toRadians(90));
                        } else {
                            action2_0 = action0_6_2.fresh()
                                    .strafeToLinearHeading(new Vector2d(12,40),Math.toRadians(90));
                    }
                }
            } else {
                if (colorSelector == ColorSelector.BLUE) {
                    if (sequenceSelector == SequenceSelector.GRAB1) {
                        action2_0 = action1_2_0.fresh()
                                .strafeToLinearHeading(new Vector2d(38, -15), Math.toRadians(270));
                    } else if (sequenceSelector == SequenceSelector.GRAB2) {
                        action2_0 = action1_4_1.fresh()
                                .strafeToLinearHeading(new Vector2d(38, -15), Math.toRadians(270));
                    } else {
                        action2_0 = action1_6_2.fresh()
                                .strafeToLinearHeading(new Vector2d(38, -15), Math.toRadians(270));
                    }
                } else {
                    if (sequenceSelector == SequenceSelector.GRAB1) {
                        action2_0 = action1_2_0.fresh()
                                .strafeToLinearHeading(new Vector2d(30,15), Math.toRadians(90));
                    } else if (sequenceSelector == SequenceSelector.GRAB2) {
                        action2_0 = action1_4_1.fresh()
                                .strafeToLinearHeading(new Vector2d(30,15), Math.toRadians(90));
                    } else {
                        action2_0 = action1_6_2.fresh()
                                .strafeToLinearHeading(new Vector2d(30,15), Math.toRadians(90));
                    }
                }
            }

        waitForStart();
        if (isStopRequested()) return;

        teamColor = colorSelector;
        teamSide = autoSelector;

        Action launchClose;
        Action loadFirstMagClose;
        Action releaseBalls;
        Action backToLaunchClose1;
        Action loadSecondMagClose;
        Action backToLaunchClose2;
        Action loadThirdMagClose;
        Action backToLaunchClose3;

        Action launchFar;
        Action loadFirstMagFar;

        Action loadFirstMagFarAlt;
        Action backToLaunchFar1Alt;

        Action backToLaunchFar1;
        Action loadSecondMagFar;
        Action backToLaunchFar2;
        Action loadThirdMagFar;
        Action backToLaunchFar3;

        Action loadFirstMag;
        Action backToLaunch1;
        Action loadSecondMag;
        Action backToLaunch2;
        Action loadThirdMag;
        Action backToLaunch3;

        Action finalPosition;

        launchClose = action0_0.build();
        loadFirstMagClose = action0_1.build();
        releaseBalls = action0_1_Extension.build();
        backToLaunchClose1 = action0_2_0.build();
        loadSecondMagClose = action0_3.build();
        backToLaunchClose2 = action0_4_1.build();
        loadThirdMagClose = action0_5.build();
        backToLaunchClose3 = action0_6_2.build();


        launchFar = action1_0.build();
        loadFirstMagFar = action1_1.build();

        loadFirstMagFarAlt = action1_1_ALTERNATE.build();
        backToLaunchFar1Alt = action1_2_0_ALTERNATE.build();

        backToLaunchFar1 = action1_2_0.build();
        loadSecondMagFar = action1_3.build();
        backToLaunchFar2 = action1_4_1.build();
        loadThirdMagFar = action1_5.build();
        backToLaunchFar3 = action1_6_2.build();

        finalPosition = action2_0.build();

        if(autoSelector == AutoSelector.CLOSE) {
            loadFirstMag = new SequentialAction(
              loadFirstMagClose,
              releaseBalls
            );
            loadSecondMag = loadSecondMagClose;
            loadThirdMag = loadThirdMagClose;
            backToLaunch1 = backToLaunchClose1;
            backToLaunch2 = backToLaunchClose2;
            backToLaunch3 = backToLaunchClose3;
        } else {
            loadFirstMag = loadFirstMagFar;
            loadSecondMag = loadSecondMagFar;
            loadThirdMag = loadThirdMagFar;
            backToLaunch1 = backToLaunchFar1;
            backToLaunch2 = backToLaunchFar2;
            backToLaunch3 = backToLaunchFar3;
            if (sequenceSelector == SequenceSelector.GRABHP) {
                loadFirstMag = loadFirstMagFarAlt;
                backToLaunch1 = backToLaunchFar1Alt;
                backToLaunch3 = backToLaunchFar1;
                loadThirdMag = loadFirstMagFar;
            }
        }


        Action setHood;

        SequentialAction grabOne = new SequentialAction(
                loadFirstMag,
                backToLaunch1,
                r.Shoot()
        );

        SequentialAction grabTwo = new SequentialAction(
                loadFirstMag,
                backToLaunch1,
                r.Shoot(),
                loadSecondMag,
                backToLaunch2,
                r.Shoot()
        );
        SequentialAction grabThree = new SequentialAction(
                loadFirstMag,
                backToLaunch1,
                r.Shoot(),
                loadSecondMag,
                backToLaunch2,
                r.Shoot(),
                loadThirdMag,
                backToLaunch3,
                r.Shoot()
        );
        SequentialAction grabHP = new SequentialAction(
                loadFirstMag,
                backToLaunch1,
                r.Shoot(),
                loadSecondMag,
                backToLaunch2,
                r.Shoot(),
                loadThirdMag,
                backToLaunch3,
                r.Shoot()
        );

        Action shootSequence;
            if (sequenceSelector == SequenceSelector.GRAB1) {
                shootSequence = grabOne;
            } else if (sequenceSelector == SequenceSelector.GRAB2) {
                shootSequence = grabTwo;
            } else if (sequenceSelector == SequenceSelector.GRAB3){
                shootSequence = grabThree;
            } else {
                shootSequence = grabHP;
            }

        if (autoSelector == AutoSelector.CLOSE) {
                Actions.runBlocking(new ParallelAction(
                        new SequentialAction(
                                new SleepAction(SLEEPY_TIME),
                                r.ActivateShooter(),
                                launchClose,
                                r.Shoot(),
                                shootSequence,
                                finalPosition
                        ), r.setLightsforShooter()
                        )
                );
        } else if (autoSelector == AutoSelector.FAR) {
                Actions.runBlocking(new ParallelAction(
                        new SequentialAction(
                                new SleepAction(SLEEPY_TIME),
                                r.ActivateShooter(),
                                launchFar,
                                r.Shoot(),
                                shootSequence,
                                finalPosition
                        ), r.setLightsforShooter()
                        )
                );
        }
    }
}