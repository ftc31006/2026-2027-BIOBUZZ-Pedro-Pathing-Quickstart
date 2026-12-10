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
    FlywheelPID Nectar_Cannon;

    @Override
    public void init() {
        Nectar_Cannon = new FlywheelPID();
        Nectar_Cannon.init(hardwareMap, "Nectar_Cannon");
    }

    @Override
    public void start() {
    }

    @Override
    public void loop() {
        double power = Nectar_Cannon.setMotorRPM(5100);
        telemetry.addData("N power", power);
        telemetry.addData("N actual", Nectar_Cannon.getVelocity());
    }
}