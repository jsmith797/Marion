// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkFlexConfig;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.CanConstants;
import frc.robot.Constants.CurrentConstants;
import frc.robot.Constants.VacumnConstants;

public class Vacumn extends SubsystemBase {

  // Define Drive Train parts
    
    private SparkMax IntakeMotor = new SparkMax(CanConstants.kIntakeLiftID,SparkLowLevel.MotorType.kBrushless);
    private SparkFlex SpinMotor1 = new SparkFlex(CanConstants.kVacuum1CanID,SparkLowLevel.MotorType.kBrushless);
    private SparkFlex SpinMotor2 = new SparkFlex(CanConstants.kVacuum2CanID,SparkLowLevel.MotorType.kBrushless);
    
    private SparkMaxConfig IntakeConfig = new SparkMaxConfig();
    private SparkFlexConfig SpinConfig1 = new SparkFlexConfig();
    private SparkFlexConfig SpinConfig2 = new SparkFlexConfig();

    private RelativeEncoder IntakeEncoder = IntakeMotor.getEncoder();
    private RelativeEncoder IntakeSpinEncoder = SpinMotor1.getEncoder();

    private SparkClosedLoopController IntakePID = SpinMotor1.getClosedLoopController();

    private DigitalInput IntakePosition = new DigitalInput(VacumnConstants.kLiftPositionChannel);
 

    //private double counter;

    @SuppressWarnings("removal")
    public Vacumn () {
      IntakeConfig.idleMode(IdleMode.kCoast);
      IntakeConfig.smartCurrentLimit(CurrentConstants.kIntakeLiftMaxCurrent);
      IntakeConfig.inverted(false);


      IntakeMotor.configure(IntakeConfig,ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);

      SpinConfig1.idleMode(IdleMode.kCoast);
      SpinConfig1.closedLoop.p(.0002);
      SpinConfig1.closedLoop.i(0.000001);
      SpinConfig1.closedLoop.d(0.00);
      SpinConfig1.smartCurrentLimit(CurrentConstants.kIntakeSpinMaxCurrent);
      SpinMotor1.configure(SpinConfig1,ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);

      SpinConfig2.idleMode(IdleMode.kCoast);
      SpinConfig2.smartCurrentLimit(CurrentConstants.kIntakeSpinMaxCurrent);
      SpinConfig2.follow(CanConstants.kVacuum1CanID,true);
      SpinMotor2.configure(SpinConfig2,ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);

      IntakeEncoder.setPosition(0);

      

      //counter=0;
    }

    public void MoveIntake(double speed) {
      IntakeMotor.set(speed);
    }

    public void Spin(double speed) {
      SpinMotor1.set(speed);
    }
    
    public void SpinPID (double speed) {
      IntakePID.setSetpoint(speed,ControlType.kVelocity);

    }

    public boolean IntakeUp () {
      return !IntakePosition.get();
    }

    public double getEncoder() {
      return IntakeEncoder.getPosition()*-1.0;
    }

    public void resetIntakePosition() {
      IntakeEncoder.setPosition(0);
    }

    public double getVelocity() {
      return IntakeSpinEncoder.getVelocity();
    }

    public double getMotorTemp (SparkFlex motor) {
      return  motor.getMotorTemperature();
    }
  public double getMotorCurrent (SparkFlex motor) {
      return motor.getOutputCurrent();
    }
    public double getMotorTemp (SparkMax motor) {
      return motor.getMotorTemperature();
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
    /* add print to shuffleboard position indicator
     * add print to shuffleboard encorder positon
     */

     //temporary
     /*
     if (counter > 10) {
      System.out.print("Intake Position: ");
      System.out.println(getEncoder());
      counter = 0;
    }
    counter++;
    */
    SmartDashboard.putBoolean("Intake Switch", IntakeUp());
    SmartDashboard.putNumber("Intake Position", getEncoder());
    SmartDashboard.putNumber("Intake Velocity", getVelocity());
    SmartDashboard.putNumber("Intake Lift Motor Temp", getMotorTemp(IntakeMotor));
    SmartDashboard.putNumber("Intake Spin Motor1 Temp", getMotorTemp(SpinMotor1));
    SmartDashboard.putNumber("Intake Spin Motor2 Temp", getMotorTemp(SpinMotor1));
    SmartDashboard.putNumber("Intake Lift Motor Current", getMotorCurrent(IntakeMotor));
    SmartDashboard.putNumber("Intake Spin Motor1 Current", getMotorCurrent(SpinMotor1));
    SmartDashboard.putNumber("Intake Spin Motor2 Current", getMotorCurrent(SpinMotor1));
  }

}
