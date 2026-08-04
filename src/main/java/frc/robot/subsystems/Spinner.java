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

public class Spinner extends SubsystemBase {

  // Define Drive Train parts
    
    
  
    private SparkMax SpindexerMotor = new SparkMax(CanConstants.kIndexerCanID,SparkLowLevel.MotorType.kBrushless);
    private SparkMaxConfig SpindexerConfig = new SparkMaxConfig();
    private RelativeEncoder SpindexerEncoder = SpindexerMotor.getEncoder();
    
    private SparkMax ExtraSpinMotor = new SparkMax(CanConstants.kExtraIndexerCanID,SparkLowLevel.MotorType.kBrushless);
    private SparkMaxConfig ExtraSpinConfig = new SparkMaxConfig();
    private RelativeEncoder ExtraSpinEncoder = ExtraSpinMotor.getEncoder();

    @SuppressWarnings("removal")
    public Spinner () {

      SpindexerConfig.idleMode(IdleMode.kBrake);
      SpindexerConfig.smartCurrentLimit(CurrentConstants.kIndexerMaxCurrent);
      SpindexerMotor.configure(SpindexerConfig,ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);
      
      SpindexerEncoder.setPosition(0);

      ExtraSpinConfig.idleMode(IdleMode.kBrake);
      ExtraSpinConfig.smartCurrentLimit(CurrentConstants.kIndexerMaxCurrent);
      ExtraSpinMotor.configure(ExtraSpinConfig,ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);
      
      ExtraSpinEncoder.setPosition(0);

    }

    public void MoveIndexer(double speed) {
      SpindexerMotor.set(speed);
      ExtraSpinMotor.set(-speed);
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
   
   
    SmartDashboard.putNumber("Indexer Motor Temp", getMotorTemp(SpindexerMotor));
    
   
    SmartDashboard.putNumber("Indexer  Motor Current", getMotorCurrent(SpindexerMotor));
  
    SmartDashboard.putNumber("Extra Indexer Motor Current", getMotorCurrent(ExtraSpinMotor));
  }

}
