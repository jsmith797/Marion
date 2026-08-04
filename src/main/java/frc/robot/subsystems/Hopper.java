// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.CanConstants;
import frc.robot.Constants.CurrentConstants;
import frc.robot.Constants.HopperConstants;

public class Hopper extends SubsystemBase {

  // Define Drive Train parts
    
    private SparkMax HopperMotor = new SparkMax(CanConstants.kHopperCanID,SparkLowLevel.MotorType.kBrushless);
    
    private SparkMaxConfig HopperConfig = new SparkMaxConfig();
   
    private RelativeEncoder HopperEncoder = HopperMotor.getEncoder();

    private DigitalInput HopperClosed = new DigitalInput(HopperConstants.kHopperPositionChannel);
    
    //private double counter;

    @SuppressWarnings("removal")
    public Hopper () {
      HopperConfig.idleMode(IdleMode.kBrake);
      HopperConfig.inverted(false);
      HopperConfig.smartCurrentLimit(CurrentConstants.kHopperMaxCurrent);
      HopperMotor.configure(HopperConfig,ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);

      HopperEncoder.setPosition(0);

      //counter=0;
    }

    public void MoveHopper(double speed) {
      HopperMotor.set(speed);
    }

    public double getEncoder() {
      return HopperEncoder.getPosition();
    }

    public void resetEncoder() {
      HopperEncoder.setPosition(0);
    }

    public double Thermal() {
      return HopperMotor.getMotorTemperature();
    }
    
    public boolean getHopperSwitch() {
      return !HopperClosed.get();
    }

    public double getMotorTemp (SparkMax motor) {
      return  motor.getMotorTemperature();
    }
  /**
   * Example command factory method.
   *
   * @return a command
   */
  public Command exampleMethodCommand() {
    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return runOnce(
        () -> {
          /* one-time action goes here */
        });
  }

 
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    /*
    if (counter > 10) {
      System.out.println(getEncoder());
      counter = 0;
    }
    counter++;
    */ 
    SmartDashboard.putNumber("Hopper Position",getEncoder());
    SmartDashboard.putBoolean("Hopper Switch", getHopperSwitch());
    SmartDashboard.putNumber("Hopper Motor Temp", getMotorTemp(HopperMotor));
  }

}
