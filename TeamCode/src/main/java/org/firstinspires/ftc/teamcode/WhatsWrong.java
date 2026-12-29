package org.firstinspires.ftc.teamcode;

import android.app.Activity;
import android.view.View;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.PwmControl;
import com.qualcomm.robotcore.hardware.ServoImplEx;

import org.firstinspires.ftc.teamcode.pedro.FlywheelPID;

@TeleOp(name = "What's Wrong?", group = "Robot")
public class WhatsWrong extends OpMode {
    FlywheelPID Pollen_Cannon;

    @Override
    public void init() {
        Pollen_Cannon = new FlywheelPID();
        Pollen_Cannon.init(hardwareMap, "Pollen_Cannon",0.000166, 0.044, 0.000803);
    }

    @Override
    public void start() {
    }

    @Override
    public void loop() {

        double power = Pollen_Cannon.setMotorRPM(400);
        telemetry.addData("P power", power);
        telemetry.addData("P actual", Pollen_Cannon.getVelocity());

    }
}
// push and set blue