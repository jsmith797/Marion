// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.Hopper;
import frc.robot.subsystems.Vacumn;
import edu.wpi.first.wpilibj2.command.Command;

/** An example command that uses an example subsystem. */
public class LowerIntake extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final Vacumn s_Vacumn;
  private final Hopper s_Hopper;
  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */
  public LowerIntake(Vacumn vacumn, Hopper hopper) {
    s_Vacumn = vacumn;
    s_Hopper = hopper;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(s_Vacumn);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
      
   // if ((s_Vacumn.IntakeUp())&&(s_Vacumn.getEncoder()<=5))
   if (s_Vacumn.getEncoder()<=5) 
     {
      if (!s_Hopper.getHopperSwitch()) {
       //Switch is  set, so Intake must be up
       s_Vacumn.MoveIntake(-0.3);
      }
    } 
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    s_Vacumn.MoveIntake(0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    if (s_Vacumn.getEncoder()>14.0) return true; else return false;
  }
}
