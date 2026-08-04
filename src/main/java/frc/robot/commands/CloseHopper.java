// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.Hopper;
import edu.wpi.first.wpilibj2.command.Command;

/** An example command that uses an example subsystem. */
public class CloseHopper extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final Hopper s_Hopper;
  
  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */
  public CloseHopper(Hopper hopper) {
    s_Hopper = hopper;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(s_Hopper);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
     
      s_Hopper.MoveHopper(-0.5);
    } 
  

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    s_Hopper.MoveHopper(0);
    s_Hopper.resetEncoder();

  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    if (s_Hopper.getHopperSwitch()) return true; else return false;
  }
}
