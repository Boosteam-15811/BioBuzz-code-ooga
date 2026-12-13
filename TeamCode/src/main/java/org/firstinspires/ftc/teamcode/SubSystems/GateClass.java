package org.firstinspires.ftc.teamcode.SubSystems;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class GateClass {
    private static Servo gateServo;
    private static double servoPos;
    private static boolean lastChange = false;

    public static void init(HardwareMap hardwareMap){
        gateServo = hardwareMap.servo.get("gateServo");
    }

    public static void operate(double pos){
        gateServo.setPosition(pos);

        gateServo.setPosition(servoPos);
    }

    public static void test(Gamepad gamepad){
        if (gamepad.triangle){
            if (!lastChange){
                servoPos += 0.1;
                lastChange = true;
            }
            else if (gamepad.circle){
                if (!lastChange){
                    servoPos -= 0.1;
                    lastChange = true;
                }
            }
            else {
                lastChange = false;
            }
        }
        gateServo.setPosition(servoPos);
    }
}
