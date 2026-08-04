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
import frc.robot.Constants.CurrentConstants;

public class BallLift extends SubsystemBase {

  // Define Motors
    private SparkMax LiftMotor = new SparkMax(CanConstants.kLiftCanID,SparkLowLevel.MotorType.kBrushless);
    
    private SparkMaxConfig LiftConfig = new SparkMaxConfig();
        
    private RelativeEncoder LiftEncoder = LiftMotor.getEncoder();
    
        

    @SuppressWarnings("removal")
    public BallLift () {

      LiftConfig.idleMode(IdleMode.kBrake);
      LiftConfig.inverted(false);
      LiftConfig.smartCurrentLimit(CurrentConstants.kBallLiftMaxCurrent);
      LiftMotor.configure(LiftConfig,ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);

      LiftEncoder.setPosition(0);

    }

    public void MoveLift(double speed) {
      LiftMotor.set(speed);
    }


    public double getEncoder() {
      return LiftEncoder.getPosition();
    }

    public void resetEncoder() {
      LiftEncoder.setPosition(0);
    }

    public double getMotorTemp (SparkMax motor) {
      return  motor.getMotorTemperature();
    }

    public double getMotorCurrent (SparkMax motor) {
      return motor.getOutputCurrent();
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
    
    SmartDashboard.putNumber("Ball Lift Motor Temp", getMotorTemp(LiftMotor));

    SmartDashboard.putNumber("Ball Lift Motor Current", getMotorCurrent(LiftMotor));
    
  }

}
