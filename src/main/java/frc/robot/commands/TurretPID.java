// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.Turret;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import java.lang.Math;

import java.util.function.Supplier;

/** An example command that uses an example subsystem. */
public class TurretPID extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final Turret s_Turret;
  private final Supplier<Double> azimuthSupplier;
  double count;
  double desiredPostion;
  boolean setCalibration;  

  //Optional fallback
  private double lastValidAzimuth = 0; // May want to change depending on constraints.
  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */
  public TurretPID(
    Turret turret,
    Supplier<Double> azimuthSupplier) {
    this.s_Turret = turret;
    this.azimuthSupplier = azimuthSupplier; 

    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(s_Turret);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    setCalibration = true;
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
        if (setCalibration == true){ 
        while (s_Turret.TurretCentered() != true ){
            s_Turret.MoveTurret(-0.1);
            SmartDashboard.putBoolean("TurretPID/Calibrated", setCalibration);
        }
        setCalibration = false;
        s_Turret.MoveTurret(0); 
      }
      else {
          setCalibration = false;
          SmartDashboard.putBoolean("TurretPID/Calibrated", setCalibration);
          double azimuth = azimuthSupplier.get()*10-1.071;
          azimuth = Math.max(Math.min(azimuth,13.5), -34.5); //Constrain motion between 13.5 and -34.5 units (whatever the encoder readings are)
          s_Turret.SetTurretPosition(azimuth);

      //Confirms command is received
      SmartDashboard.putNumber("TurretPID/ActiveAzimuth",azimuth);
      
      }
    } 
  

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    s_Turret.MoveTurret(0);
    System.out.println ("exiting TurretPID");
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    double error;
    error = s_Turret.getTurretEncoder() - desiredPostion;

   return false; 
  }
}
