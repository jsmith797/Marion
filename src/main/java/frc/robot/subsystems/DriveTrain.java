// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.simulation.DifferentialDrivetrainSim;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.CanConstants;
import frc.robot.Constants.CurrentConstants;

import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.util.Units;


public class DriveTrain extends SubsystemBase {

  // Motors
    private SparkFlex RightFront = new SparkFlex(
      CanConstants.kRightFrontCanID,
      SparkLowLevel.MotorType.kBrushless);

    private SparkFlex LeftFront = new SparkFlex(
      CanConstants.kLeftFrontCanID,
      SparkLowLevel.MotorType.kBrushless);

    private SparkFlex RightRear = new SparkFlex(
      CanConstants.kRightRearCanID,
      SparkLowLevel.MotorType.kBrushless);

    private SparkFlex LeftRear = new SparkFlex(
      CanConstants.kLeftRearCanID,
      SparkLowLevel.MotorType.kBrushless);

  // Configs
    private SparkFlexConfig RFConfig = new SparkFlexConfig();
    private SparkFlexConfig RRConfig = new SparkFlexConfig();
    private SparkFlexConfig LFConfig = new SparkFlexConfig();
    private SparkFlexConfig LRConfig = new SparkFlexConfig();
    
    private DifferentialDrive MarionDrive = new DifferentialDrive(RightFront,LeftFront); // May run into issues here
 
    private RelativeEncoder rfEncoder = RightFront.getEncoder();

    //Sim 
    private DifferentialDrivetrainSim driveSim;
    private Pose2d simPose = new Pose2d();

    // CONSTRUCTOR
    @SuppressWarnings("removal")
    public DriveTrain () {

      //Front Right
      RFConfig.idleMode(IdleMode.kCoast);
      RFConfig.inverted(true);
      RFConfig.smartCurrentLimit(CurrentConstants.kDriveTrainMaxCurrent);
      RightFront.configure(RFConfig,ResetMode.kResetSafeParameters,
          PersistMode.kPersistParameters);

      //Front Left
      LFConfig.idleMode(IdleMode.kCoast);
      LFConfig.smartCurrentLimit(CurrentConstants.kDriveTrainMaxCurrent);
      LeftFront.configure(LFConfig,ResetMode.kResetSafeParameters,
          PersistMode.kPersistParameters);

      //Rear Right
      RRConfig.idleMode(IdleMode.kCoast);
      RRConfig.inverted(true);
      RRConfig.smartCurrentLimit(CurrentConstants.kDriveTrainMaxCurrent);
      RRConfig.follow(RightFront);
      RightRear.configure(RRConfig,ResetMode.kResetSafeParameters, 
          PersistMode.kPersistParameters);

      //Rear Left
      LRConfig.idleMode(IdleMode.kCoast);
      LRConfig.follow(LeftFront);
      LRConfig.smartCurrentLimit(CurrentConstants.kDriveTrainMaxCurrent);
      LeftRear.configure(LRConfig,ResetMode.kResetSafeParameters,
          PersistMode.kPersistParameters);

      rfEncoder.setPosition(0);

      // DiffDrive Sim  Stetup
      if (RobotBase.isSimulation()) {
        driveSim = new DifferentialDrivetrainSim(
            DCMotor.getNEO(2),          // 2 motors per side
            7.5,                        // gearing (adjust later)
            7.5,               // moment of inertia (approx)
            60.0,                       // mass (kg)
            Units.inchesToMeters(3),    // wheel radius
            Units.inchesToMeters(24),   // track width
            null
    );
  }
}
    // DRIVE CONTROL
    public void drive(double forward, double rotation) {
      MarionDrive.arcadeDrive(forward, rotation);
    }

    public void stop() {
      RightFront.set(0);
      LeftFront.set(0);
      RightRear.set(0);
      LeftRear.set(0);  
    }

    // Encoder
    public double getEncoder() {
      return rfEncoder.getPosition();
    }

    public void resetEncoder() {
      rfEncoder.setPosition(0);
    }

  // ---------------- POSE (USED BY VISION) ----------------
  public Pose2d getPose() {
    if (RobotBase.isSimulation()) {
      return simPose;
    } else {
      // Add odometry here (For sensor fusion)
      return new Pose2d();
    }
  }
 
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    SmartDashboard.putNumber("RF Encoder",getEncoder());
  }

  @Override
  public void simulationPeriodic() {

    if (driveSim == null) return;

    // Feed motor outputs into sim
    double leftVolts = LeftFront.get() * 12.0;
    double rightVolts = RightFront.get() * 12.0;

    driveSim.setInputs(leftVolts, rightVolts);

    driveSim.update(0.02);

    simPose = driveSim.getPose();

    SmartDashboard.putString("Sim Pose", simPose.toString());
  }

}
