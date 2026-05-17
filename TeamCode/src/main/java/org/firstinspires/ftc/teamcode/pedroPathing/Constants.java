package org.firstinspires.ftc.teamcode.pedroPathing;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.control.PIDFCoefficients;
import com.pedropathing.control.FilteredPIDFCoefficients;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.FollowerConstants;
import com.pedropathing.ftc.FollowerBuilder;
import com.pedropathing.ftc.drivetrains.MecanumConstants;
import com.pedropathing.ftc.localization.constants.PinpointConstants;
import com.pedropathing.paths.PathConstraints;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

//@Config
@Configurable
public class Constants {

    public static FollowerConstants followerConstants = new FollowerConstants()
            .mass(12)

            .forwardZeroPowerAcceleration(-28.337846048840543)
            .lateralZeroPowerAcceleration(-68.4923266309245)
            .centripetalScaling(0)

            .useSecondaryDrivePIDF(true)
            .useSecondaryTranslationalPIDF(true)
            .useSecondaryHeadingPIDF(true)

            .translationalPIDFCoefficients(new PIDFCoefficients(
                    0.06,
                    0,
                    0.01,
                    0.015
            ))
            .translationalPIDFSwitch(4)
            .secondaryTranslationalPIDFCoefficients(new PIDFCoefficients(
                    0.04,
                    0,
                    0.007,
                    0.1
            ))
            .headingPIDFCoefficients(new PIDFCoefficients(
                    0.34,
                    0,
                    0,
                    0.06
            ))
            .secondaryHeadingPIDFCoefficients(new PIDFCoefficients(
                    2.5,
                    0,
                    0.1,
                    0.0005
            ))
            .drivePIDFCoefficients(new FilteredPIDFCoefficients(
                    0.008,
                    0,
                    0.0003,
                    0.35,
                    0.05
            ))
            .secondaryDrivePIDFCoefficients(new FilteredPIDFCoefficients(
                    0.02,
                    0,
                    0.000005,
                    0.6,
                    0.01
            ))
            .drivePIDFSwitch(15)
            .centripetalScaling(0.0005);

    public static MecanumConstants driveConstants = new MecanumConstants()
            .leftFrontMotorName("Lf")
            .leftRearMotorName("LB")
            .rightFrontMotorName("Rf")
            .rightRearMotorName("RB")
            .leftFrontMotorDirection(DcMotorSimple.Direction.REVERSE)
            .leftRearMotorDirection(DcMotorSimple.Direction.FORWARD)
            .rightFrontMotorDirection(DcMotorSimple.Direction.FORWARD)
            .rightRearMotorDirection(DcMotorSimple.Direction.REVERSE)
            .xVelocity(82.7710979792077)
            .yVelocity(64.92253437192423);

    public static PinpointConstants localizerConstants = new PinpointConstants()
            .forwardPodY(-3.813664954478348)//-3.786)
            .strafePodX(-1.0044690229761315)//-1.181)
            .forwardEncoderDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD)
            .strafeEncoderDirection(GoBildaPinpointDriver.EncoderDirection.REVERSED);

    /**
     These are the PathConstraints in order:
     tValueConstraint, velocityConstraint, translationalConstraint, headingConstraint, timeoutConstraint,
     brakingStrength, BEZIER_CURVE_SEARCH_LIMIT, brakingStart

     The BEZIER_CURVE_SEARCH_LIMIT should typically be left at 10 and shouldn't be changed.
     */

    public static PathConstraints pathConstraints = new PathConstraints(
            0.95,
            0.1,
            0.1,
            0.009,
            50,
            1.3,
            10,
            1
    );

    //Add custom localizers or drivetrains here
    public static Follower createFollower(HardwareMap hardwareMap) {
        return new FollowerBuilder(followerConstants, hardwareMap)
                .mecanumDrivetrain(driveConstants)
                .pinpointLocalizer(localizerConstants)
                .pathConstraints(pathConstraints)
                .build();
    }
}
//package org.firstinspires.ftc.teamcode.pedroPathing;
//
//import com.pedropathing.control.PIDFCoefficients;
//import com.pedropathing.control.FilteredPIDFCoefficients;
//import com.pedropathing.follower.Follower;
//import com.pedropathing.follower.FollowerConstants;
//import com.pedropathing.ftc.FollowerBuilder;
//import com.pedropathing.ftc.drivetrains.MecanumConstants;
//import com.pedropathing.ftc.localization.constants.PinpointConstants;
//import com.pedropathing.paths.PathConstraints;
//import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
//import com.qualcomm.robotcore.hardware.DcMotorSimple;
//import com.qualcomm.robotcore.hardware.HardwareMap;
//
//public class Constants {
//    public static FollowerConstants followerConstants = new FollowerConstants()
//            .mass(16.2)
//            .forwardZeroPowerAcceleration(-25.9346931313679598)
//            .lateralZeroPowerAcceleration(-67.342491844080064)
//            .translationalPIDFCoefficients(new PIDFCoefficients(
//                    0.03,
//                    0,
//                    0,
//                    0.015
//            ))
//            .translationalPIDFSwitch(4)
//            .secondaryTranslationalPIDFCoefficients(new PIDFCoefficients(
//                    0.4,
//                    0,
//                    0.005,
//                    0.0006
//            ))
//            .headingPIDFCoefficients(new PIDFCoefficients(
//                    0.8,
//                    0,
//                    0,
//                    0.01
//            ))
//            .secondaryHeadingPIDFCoefficients(new PIDFCoefficients(
//                    2.5,
//                    0,
//                    0.1,
//                    0.0005
//            ))
//            .drivePIDFCoefficients(new FilteredPIDFCoefficients(
//                    0.1,
//                    0,
//                    0.00035,
//                    0.6,
//                    0.015
//            ))
//            .secondaryDrivePIDFCoefficients(new FilteredPIDFCoefficients(
//                    0.02,
//                    0,
//                    0.000005,
//                    0.6,
//                    0.01
//            ))
//            .drivePIDFSwitch(15)
//            .centripetalScaling(0.0005);
//
//    public static MecanumConstants driveConstants = new MecanumConstants()
//            .leftFrontMotorName("lf")
//            .leftRearMotorName("lB")
//            .rightFrontMotorName("rf")
//            .rightRearMotorName("rB")
//            .leftFrontMotorDirection(DcMotorSimple.Direction.REVERSE)
//            .leftRearMotorDirection(DcMotorSimple.Direction.REVERSE)
//            .rightFrontMotorDirection(DcMotorSimple.Direction.FORWARD)
//            .rightRearMotorDirection(DcMotorSimple.Direction.FORWARD)
//            .xVelocity(78.261926752421046666666666666667)
//            .yVelocity(61.494551922189565);
//
//    public static PinpointConstants localizerConstants = new PinpointConstants()
//            .forwardPodY(0.75)
//            .strafePodX(-6.6)
//            .forwardEncoderDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD)
//            .strafeEncoderDirection(GoBildaPinpointDriver.EncoderDirection.REVERSED);
//
//    /**
//     These are the PathConstraints in order:
//     tValueConstraint, velocityConstraint, translationalConstraint, headingConstraint, timeoutConstraint,
//     brakingStrength, BEZIER_CURVE_SEARCH_LIMIT, brakingStart
//
//     The BEZIER_CURVE_SEARCH_LIMIT should typically be left at 10 and shouldn't be changed.
//     */
//
//    public static PathConstraints pathConstraints = new PathConstraints(
//            0.995,
//            0.1,
//            0.1,
//            0.009,
//            50,
//            1.25,
//            10,
//            1
//    );
//
//    //Add custom localizers or drivetrains here
//    public static Follower createFollower(HardwareMap hardwareMap) {
//        return new FollowerBuilder(followerConstants, hardwareMap)
//                .mecanumDrivetrain(driveConstants)
//                .pinpointLocalizer(localizerConstants)
//                .pathConstraints(pathConstraints)
//                .build();
//    }
//}