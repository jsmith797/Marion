// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.Climber;

import edu.wpi.first.wpilibj2.command.Command;

/** An example command that uses an example subsystem. */
public class AutoClimbLower extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final Climber s_Climber;
  
  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */
  public AutoClimbLower(Climber climber) {
    this.s_Climber = climber;
    
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(s_Climber);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
       s_Climber.MoveClimb(-0.7);
          
      
    } 
  

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    s_Climber.MoveClimb(0);
    

  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    if (s_Climber.getEncoder()<30) return true;
    else return false;
  }
}
