package org.firstinspires.ftc.teamcode.Robot.FirstComp.FirstCompAuto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
@Disabled
@Autonomous(name = "Menu Test")
public class AutoSelectorTest extends LinearOpMode {

    // Declare OpMode members.
    private ElapsedTime clock = new ElapsedTime();
    public static double DELAY = 250;
    public enum TeamColor {RED, BLUE}
    public enum AutoStart {NEAR, FAR}
    public int delayTime = 0;
    TeamColor teamColor = TeamColor.BLUE;
    AutoStart autoStart = AutoStart.NEAR;

    @Override
    public void runOpMode() {
        int selector = 0;
        int selectorMAX = 3;

        while (opModeInInit()){
            String menu0 = "Team Color: "+teamColor.toString();
            String menu1 = "BLAH";
            String menu2 = "Delay Time: "+delayTime;
            String menu3 = "BLAH";
            String pointer = ">>>|";
            String noPointer = "   |";
            String menu00 = "";
            String menu01 = "";
            String menu02 = "";
            String menu03 = "";
            boolean dpup = gamepad1.dpadUpWasPressed();
            boolean dpdown = gamepad1.dpadDownWasPressed();
            boolean a = gamepad1.aWasPressed();
            if(dpdown) {selector+= 1;}
            if (dpup){selector-= 1;}
            if (selector > selectorMAX){selector = selectorMAX;}
            if (selector < 0){selector = 0;}

            switch(selector){
                case 0:
                    if (a){

                        if (teamColor == TeamColor.BLUE) {
                            teamColor = TeamColor.RED;
                        }
                        else if(teamColor == TeamColor.RED){
                            teamColor = TeamColor.BLUE;
                        }


                    }
                    menu00 = pointer+menu0;
                    menu01 = noPointer+menu1;
                    menu02 = noPointer+menu2;
                    menu03 = noPointer+menu3;
                    break;
                case 1:
                    if (a){
                        if (clockCheck()){

                        }

                    }
                    menu00 = noPointer+menu0;
                    menu01 = pointer+menu1;
                    menu02 = noPointer+menu2;
                    menu03 = noPointer+menu3;
                    break;
                case 2:
                    if (a){
                        if (clockCheck()){

                        }
                    }
                    menu00 = noPointer+menu0;
                    menu01 = noPointer+menu1;
                    menu02 = pointer+menu2;
                    menu03 = noPointer+menu3;
                    break;
                case 3:
                    if (a){
                        if (clockCheck()){

                        }

                    }
                    menu00 = noPointer+menu0;
                    menu01 = noPointer+menu1;
                    menu02 = noPointer+menu2;
                    menu03 = pointer+menu3;
                    break;
            }
            telemetry.addLine(menu00);
            telemetry.addLine(menu01);
            telemetry.addLine(menu02);
            telemetry.addLine(menu03);
            telemetry.update();
            //TODO you can probably move most of this into a method so it doesn't take up so much space at the start.



        }

        // run until the end of the match (driver presses STOP)
        while (opModeIsActive()) {

            telemetry.update();
        }
    }
    public boolean clockCheck(){
        if (clock.milliseconds() > DELAY){
            clock.reset();
            return true;
        }
        else{
            return false;
        }

    }
}


