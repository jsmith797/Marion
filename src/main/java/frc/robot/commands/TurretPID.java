// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.Turret;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;

import java.util.function.Supplier;

/** An example command that uses an example subsystem. */
public class TurretPID extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final Turret s_Turret;

  private final Supplier<Double> azimuthSupplier;
  double count;
  double desiredPostion;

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
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {

      double azimuth = azimuthSupplier.get();

      s_Turret.SetTurretPosition(azimuth);


      //Confirms command is received
      SmartDashboard.putNumber("TurretPID/Active Azimuth",azimuth);
      
      
    } 
  

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    s_Turret.MoveTurret(0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    double error;
    error = s_Turret.getTurretEncoder() - desiredPostion;

    if (error < 0)  error = error * -1.0;

     if (error < 0.5) return true;
      else return false; 
  }
}
