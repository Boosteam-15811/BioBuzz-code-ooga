package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.teamcode.SubSystems.DriveTrain.DriveClass.imuReset;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.teamcode.SubSystems.DriveTrain.DriveClass;
import org.firstinspires.ftc.teamcode.SubSystems.GateClass;
import org.firstinspires.ftc.teamcode.SubSystems.Intake.IntakeClass;
import org.firstinspires.ftc.teamcode.SubSystems.Shooter.ShooterClass;

@com.qualcomm.robotcore.eventloop.opmode.TeleOp
public class TeleOp extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {

        DriveClass.init(hardwareMap);
        IntakeClass.init(hardwareMap);
        ShooterClass.init(hardwareMap);
        GateClass.init(hardwareMap);
        GateClass.test(gamepad1);

        waitForStart();
        while(opModeIsActive()){
            if (gamepad1.options){
                imuReset(gamepad1);
            }
            DriveClass.fieldArcade(gamepad1.left_stick_x, -gamepad1.left_stick_y, gamepad1.right_stick_x);

            if (gamepad1.right_trigger > 0){
                IntakeClass.operate(1);
            }
            else if (gamepad1.left_trigger > 0){
                IntakeClass.operate(-1);
            }
            else {
                IntakeClass.operate(0);
            }

            if (gamepad1.square){
                ShooterClass.setSpeed(4000);
                GateClass.operate(0.5);
            }
            else if(gamepad1.cross){
                ShooterClass.setSpeed(0);
                GateClass.operate(0);
            }
        }
    }
}
