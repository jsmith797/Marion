// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.Climber;
import frc.robot.subsystems.Hopper;
import frc.robot.subsystems.Vacumn;
import edu.wpi.first.wpilibj2.command.Command;

/** An example command that uses an example subsystem. */
public class ClimberRaise extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final Climber s_Climber;
  private final Hopper s_Hopper;
  private final Vacumn s_Vacumn;
  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */
  public ClimberRaise(Climber climber, Hopper hopper, Vacumn vacumn) {
    this.s_Climber = climber;
    this.s_Hopper = hopper;
    this.s_Vacumn = vacumn;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(s_Climber);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    double position = s_Climber.getEncoder();

     //if (s_Vacumn.IntakeUp()){
        //if (s_Hopper.getHopperSwitch()) {
          if (position<135) s_Climber.MoveClimb(0.7);
          else s_Climber.MoveClimb(0);
        //} else System.out.println("Hopper is open");
      //
      //} else System.out.println("Intake is down");
    } 
  

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    s_Climber.MoveClimb(0);
    

  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
