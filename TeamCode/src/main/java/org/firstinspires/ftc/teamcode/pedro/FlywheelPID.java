package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class FlywheelPID {
   DcMotorEx Cannon;


   private double encoderCPM = 28;

   private double kv, ks , kp;

   public void init(HardwareMap hwMap, String cannonName, double kv, double ks, double kp ) {
      Cannon = hwMap.get(DcMotorEx.class, cannonName);
      Cannon.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
      Cannon.setDirection(DcMotorSimple.Direction.REVERSE);
      this.kv = kv;
      this.ks = ks;
      this.kp = kp;
   }

   public double getVelocity(){
      return Cannon.getVelocity();
   }
   public void setMotorPower(double power) {
      Cannon.setPower(power);
   }

   public double setMotorRPM(double targetRPM){
      //call this every time
      double error = targetRPM - getRPM();
      double ff = (kv * targetRPM) + ks;
      double fb = error * kp;
      double power = ff + fb;

      setMotorPower(power);
      return power;
   }

   public double getTicksPerSec(){
      return Cannon.getVelocity();
   }

   public double getRPM(){
      return ((getTicksPerSec()/encoderCPM) * 60);
   }

}
