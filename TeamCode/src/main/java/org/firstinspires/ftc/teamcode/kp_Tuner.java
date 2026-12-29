package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.PwmControl;
import com.qualcomm.robotcore.hardware.ServoImplEx;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.pedro.FlywheelPID;

@TeleOp
public class kp_Tuner extends OpMode {
    FlywheelPID flywheel = new FlywheelPID();
    ServoImplEx Pollen_Kicker;
    public static double kv = .000166;
    public double ks = .044;
    public double kp = 0.000803;
    public double goalRPM = RampageConstants.PollenCannonVelocity;
    double[] increments = {0.000001, 0.00001, 0.0001, 0.001, 0.01};
    int incrementsIdx = 2;
    @Override
    public void init(){
        flywheel.init(hardwareMap, "Pollen_Cannon",0.000166, 0.044, 0.000803);
        Pollen_Kicker = hardwareMap.get(ServoImplEx.class, "Pollen_Kicker");   // must match your config name
        Pollen_Kicker.setPwmRange(new PwmControl.PwmRange(500, 2500));
    }


    @Override
    public void start(){
        Pollen_Kicker.setPosition(RampageConstants.PollenKickerOpenPosition);
    }


    @Override
    public void loop(){
        if (gamepad1.dpadRightWasPressed() && incrementsIdx < 4){
            incrementsIdx++;
        }else if (gamepad1.dpadLeftWasPressed() && incrementsIdx > 0) {
            incrementsIdx--;
        }

        if (gamepad1.a){
            goalRPM = RampageConstants.PollenCannonVelocity;
        }
        else if (gamepad1.a) {
            goalRPM = 1500;
        }
        if (gamepad1.left_trigger >= .5) {
            Pollen_Kicker.setPosition(RampageConstants.PollenKickerClosedPosition);
        }
        else {
            Pollen_Kicker.setPosition(RampageConstants.PollenKickerOpenPosition);
        }


        double currentStep = increments[incrementsIdx];

        if (gamepad1.dpadUpWasPressed()) {kp += currentStep; }
        if (gamepad1.dpadDownWasPressed()) {kp -= currentStep; }

        double feedForward = (kv * goalRPM) + ks;
        double error = goalRPM - flywheel.getRPM();
        double feedBack = error * kp;

        flywheel.setMotorPower(feedForward + feedBack);

        telemetry.addData("Servo position",  Pollen_Kicker.getPosition());
        telemetry.addData("Step", "%.6f", currentStep);
        telemetry.addData("kp", "%.6f", kp);
        telemetry.addData("Error",error);
        telemetry.addData("RPM", flywheel.getRPM());
    }
}
