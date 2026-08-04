// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.DriveTrain;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.Command;

/** An example command that uses an example subsystem. */
public class StandardDrive extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final DriveTrain diffDrive;
  private DoubleSupplier forward,turn;
  
  public StandardDrive (DriveTrain drive, DoubleSupplier forward, DoubleSupplier turn){
    this.diffDrive=drive;
    this.forward = forward;
    this.turn = turn;

    addRequirements(diffDrive);
  }


  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    double forwardspeed = forward.getAsDouble();
    double turnspeed = turn.getAsDouble();

    diffDrive.drive(forwardspeed,-turnspeed);
    
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
