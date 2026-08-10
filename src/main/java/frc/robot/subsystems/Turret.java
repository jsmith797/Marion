// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import org.photonvision.PhotonCamera;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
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
import frc.robot.Constants.ShooterConstants;

public class Turret extends SubsystemBase {

  // define parts
    
    private SparkMax TurretMotor= new SparkMax(CanConstants.kTurretCanID,SparkLowLevel.MotorType.kBrushless);
    private SparkMaxConfig TurretConfig = new SparkMaxConfig();
  
    private DigitalInput TurretCenter = new DigitalInput(ShooterConstants.kTurretCenterChannel);
    
    private RelativeEncoder TurretEncoder = TurretMotor.getEncoder();
    
    private SparkClosedLoopController TurretPID = TurretMotor.getClosedLoopController();
    
    boolean setCalibration;
    @SuppressWarnings("removal")
    public Turret () {

      TurretConfig.idleMode(IdleMode.kBrake);
      TurretConfig.smartCurrentLimit(CurrentConstants.kTurretMaxCurrent);
      TurretConfig.closedLoop.p(.05);
      TurretConfig.closedLoop.i(0);
      TurretConfig.closedLoop.d(0);
      TurretConfig.closedLoop.outputRange(-0.5,0.5);
      TurretMotor.configure(TurretConfig,ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);


      TurretEncoder.setPosition(0);

      
    }

    public void MoveTurret(double speed) {
      TurretMotor.set(speed);
    }

    public void SetTurretPosition(double position) {
      TurretPID.setSetpoint(position,ControlType.kPosition);
    }

    public boolean TurretCentered () {
      return !TurretCenter.get();
    }

    public double getTurretEncoder() {
      return TurretEncoder.getPosition();
    }

    public void resetEncoder() {
      TurretEncoder.setPosition(0);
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
    // This method will be called once per scheduler run

    //print some information to screen
    SmartDashboard.putBoolean("Turret Switch", TurretCentered());
    SmartDashboard.putNumber("Turret Position", getTurretEncoder());
    SmartDashboard.putNumber("Turret Spin Motor Temp", getMotorTemp(TurretMotor));
    SmartDashboard.putNumber("Turret Motor Current",getMotorCurrent(TurretMotor));

    
    
  }

}
