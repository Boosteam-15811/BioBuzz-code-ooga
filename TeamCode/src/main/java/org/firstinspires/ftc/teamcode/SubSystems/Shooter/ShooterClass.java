package org.firstinspires.ftc.teamcode.SubSystems.Shooter;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.seattlesolvers.solverslib.controller.PIDController;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class ShooterClass {
    private static DcMotorEx topMotor;
    private static DcMotorEx bottomMotor;
    public static double targetSpeed = 0;
    public static double p = 0, i = 0, d = 0, fs = 0, fv = 0;
    public static final double tickToRPMRatio = 60.0 / 28.0;
    private static double error;
    private static final double tolerence = 50;
    private static PIDController controller;
    private static VoltageSensor voltageSensor;
    private static final double minimalVoltage = 11;

    public static void init(HardwareMap hardwareMap){
        topMotor = hardwareMap.get(DcMotorEx.class, "topMotor");
        bottomMotor = hardwareMap.get(DcMotorEx.class, "bottomMotor");

        topMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        topMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        bottomMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        topMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        bottomMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        topMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        bottomMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        controller = new PIDController(p, i, d);

        voltageSensor = hardwareMap.voltageSensor.iterator().next();
    }

    public static double pid(double targetSpeed, double currentSpeed)
    {
        controller.setPID(p, i , d);

        double pid = controller.calculate(currentSpeed , targetSpeed);

        double power = pid + fs + fv*targetSpeed;

        double voltage = Math.max(voltageSensor.getVoltage(), 8);

        double powerAdjusted = power*minimalVoltage/voltageSensor.getVoltage();

        return powerAdjusted;
    }


    public static void setSpeed(double speed){
        targetSpeed = speed;
        if (targetSpeed == 0){
            topMotor.setMotorDisable();
            bottomMotor.setMotorDisable();
        }
        else{
            topMotor.setPower(pid(targetSpeed, currentRPM()));
            bottomMotor.setPower(pid(targetSpeed, currentRPM()));
        }
    }

    public static boolean inTolerence(double speed){
        error = speed - currentRPM();

        return Math.abs(error) < tolerence;
    }

    public static double currentRPM(){
        return  tickToRPMRatio * topMotor.getVelocity();
    }

    public static void telemetry(Telemetry telemetry){
        telemetry.addData("shooter RPM", currentRPM());
        telemetry.addData("target RPM", targetSpeed);
    }
}