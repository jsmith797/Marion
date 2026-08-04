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

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.CanConstants;

public class Climber extends SubsystemBase {

  // Define Drive Train parts
    
    private SparkMax ClimbMotor = new SparkMax(CanConstants.kClimbCanID,SparkLowLevel.MotorType.kBrushless);
    
    private SparkMaxConfig ClimbConfig = new SparkMaxConfig();
   
    private RelativeEncoder ClimbEncoder = ClimbMotor.getEncoder();
    
    @SuppressWarnings("removal")
    public Climber () {
      ClimbConfig.idleMode(IdleMode.kBrake);
      ClimbConfig.inverted(false);
      ClimbMotor.configure(ClimbConfig,ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);

      ClimbEncoder.setPosition(0);
    }

    public void MoveClimb(double speed) {
      ClimbMotor.set(speed);
    }

    public double getEncoder() {
      return ClimbEncoder.getPosition();
    }

    public double getCurrent(){
       return ClimbMotor.getOutputCurrent();
    }

    public double getTemperature() {
      return ClimbMotor.getMotorTemperature();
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
    SmartDashboard.putNumber("Climber Current", getCurrent());
    SmartDashboard.putNumber("Climber Temperature", getTemperature());
    SmartDashboard.putNumber("Climber Position", getEncoder());
  }

}
