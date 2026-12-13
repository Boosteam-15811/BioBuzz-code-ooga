package org.firstinspires.ftc.teamcode.SubSystems.Intake;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class IntakeClass {
    private static DcMotor rMotor;
    private static DcMotor lMotor;

    public static void init(HardwareMap hardwareMap){
        rMotor = hardwareMap.dcMotor.get("rMotor");
        lMotor = hardwareMap.dcMotor.get("lMotor");

        rMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        rMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        lMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        rMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        lMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public static void operate(double power)
    {
        rMotor.setPower(power);
        lMotor.setPower(power);
    }
}
