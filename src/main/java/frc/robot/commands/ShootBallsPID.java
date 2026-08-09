// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.BallLift;
import frc.robot.subsystems.Shooter;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import java.lang.Math;
import java.util.function.Supplier;

/** An example command that uses an example subsystem. */
public class ShootBallsPID extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final Shooter s_Shooter;
  private final BallLift s_BallLift;
  private final Supplier<Double> distanceSupplier;

  private double lastValidDistance = 0; 

  double count,x,y;
 
     
  /**
   * Creates a new ExampleCommand.
   *
   * @param subsystem The subsystem used by this command.
   */
  public ShootBallsPID(
    Shooter shooter,
    BallLift balllift,
    Supplier<Double> distanceSupplier) {

    this.s_Shooter = shooter;
    this.s_BallLift = balllift;
    this.distanceSupplier = distanceSupplier; 

    addRequirements(s_Shooter);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {

     
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {

        // Get distance 
        double distance = distanceSupplier.get();

        // Confirms distance command is received
        SmartDashboard.putNumber("ShooterPID/Active Distance", distance);

        //Convert distance to RPM
        double rawRPM = distanceToRPM(distance);
        double targetRPM = -(Math.min(rawRPM,2000.0));
        
        //Confirm PID value is updated
        SmartDashboard.putNumber("ShooterPID/Calculated RPM", targetRPM);

          
        s_Shooter.SetFlyWheelSpeed(targetRPM);
        //if (s_Shooter.getFlyWheelVelocity()>(-500)) {
          //flywheel up to speed, start lift
        //  s_BallLift.MoveLift(-0.9);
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

    private double distanceToRPM(double distance) {

    // Shooter function
    return 1000*distance/3;

  }
}
