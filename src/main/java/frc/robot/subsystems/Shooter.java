// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.CanConstants;
import frc.robot.Constants.CurrentConstants;

public class Shooter extends SubsystemBase {

  // Define Drive Train parts
    
    private SparkMax FlyWheelMotor1 = new SparkMax(CanConstants.kFlyWheel1CanID,SparkLowLevel.MotorType.kBrushless);
    private SparkMax FlyWheelMotor2 = new SparkMax(CanConstants.kFlyWheel2CanID,SparkLowLevel.MotorType.kBrushless);
  
    private SparkMaxConfig FlyWheelConfig1 = new SparkMaxConfig();
    private SparkMaxConfig FlyWheelConfig2 = new SparkMaxConfig();
  
    private RelativeEncoder FlyWheelEncoder = FlyWheelMotor1.getEncoder();
    private SparkClosedLoopController FlyWheelPID1 = FlyWheelMotor1.getClosedLoopController();    
  
    @SuppressWarnings("removal")
    public Shooter () {

      FlyWheelConfig1.idleMode(IdleMode.kCoast);
      FlyWheelConfig1.closedLoop.p(.003);
      FlyWheelConfig1.closedLoop.i(0.0000008);
      FlyWheelConfig1.closedLoop.d(0);
      FlyWheelConfig1.closedLoop.outputRange(-1,1);
      FlyWheelConfig1.smartCurrentLimit(CurrentConstants.kFlyWheelMaxcurrent);
      FlyWheelMotor1.configure(FlyWheelConfig1,ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);

      FlyWheelConfig2.idleMode(IdleMode.kCoast);
      FlyWheelConfig2.follow(CanConstants.kFlyWheel1CanID,true);
      FlyWheelConfig2.smartCurrentLimit(CurrentConstants.kFlyWheelMaxcurrent);
      FlyWheelMotor2.configure(FlyWheelConfig2,ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);
      
      FlyWheelEncoder.setPosition(0);
      
    }

    public void MoveFlyWheel(double speed) {
      FlyWheelMotor1.set(speed);
      //FlyWheelMotor2.set(speed);
    }

    public void SetFlyWheelSpeed (double speed) {
      FlyWheelPID1.setSetpoint(speed,ControlType.kVelocity);
      //FlyWheelPID2.setSetpoint(speed,ControlType.kVelocity);
    }

    public double getRequested() {
      return FlyWheelPID1.getSetpoint();
    }
    
    public double getFlyWheelVelocity() {
      return FlyWheelEncoder.getVelocity()*-1;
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
    
    SmartDashboard.putNumber("FlyWheel Velocity", getFlyWheelVelocity());
    
    SmartDashboard.putNumber("FlyWheel 1 Motor Temp", getMotorTemp(FlyWheelMotor1));
    SmartDashboard.putNumber("FlyWheel 2 Motor Temp", getMotorTemp(FlyWheelMotor2));
        
    SmartDashboard.putNumber("FlyWheel 1 Current",getMotorCurrent(FlyWheelMotor1));
    SmartDashboard.putNumber("FlyWheel 2 Current",getMotorCurrent(FlyWheelMotor2));
  
    SmartDashboard.putNumber("FlyWheel 1 Setpoint", getRequested());

    
  }

}
