// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.BallLift;
import frc.robot.subsystems.Spinner;

import java.util.function.DoubleSupplier;

//import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;

/** An example command that uses an example subsystem. */
public class SpinIndexer extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final Spinner s_SpinIndexer;
  private final BallLift s_BallLift;
  private final DoubleSupplier trigger;
  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */
  public SpinIndexer(Spinner shooter, BallLift balllift,DoubleSupplier input) {
    s_SpinIndexer = shooter;
    s_BallLift = balllift;
    trigger = input;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(s_SpinIndexer);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {

    //SmartDashboard.putNumber("Right Trigger", trigger.getAsDouble());
    
     if (trigger.getAsDouble() > 0.5) {
      s_SpinIndexer.MoveIndexer(1);
      s_BallLift.MoveLift(-0.9);
     } else {
      s_SpinIndexer.MoveIndexer(0);
      s_BallLift.MoveLift(0);
     }
    } 
  

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    s_SpinIndexer.MoveIndexer(0);
    s_BallLift.MoveLift(0);

  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
   return false;
  }
}
