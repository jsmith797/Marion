// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.BallLift;
import frc.robot.subsystems.Shooter;
import edu.wpi.first.wpilibj2.command.Command;

/** An example command that uses an example subsystem. */
public class ShootBalls extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final Shooter s_Shooter;
  private final BallLift s_BallLift;
  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */
  public ShootBalls(Shooter shooter, BallLift balllift) {
    this.s_Shooter = shooter;
    this.s_BallLift = balllift;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(s_Shooter);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
     
      s_Shooter.MoveFlyWheel(-0.75);
      //if (s_Shooter.getFlyWheelVelocity()>750) {
        //flywheel up to speed, start lift
        //s_BallLift.MoveLift(-0.9);
        
      //}
    } 
  

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    s_BallLift.MoveLift(0);
    s_Shooter.MoveFlyWheel(0);
    
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
     return false; 
  }
}
