package frc.robot.commands;

import frc.robot.subsystems.BallLift;
import frc.robot.subsystems.Shooter;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;

import java.util.function.Supplier;

import com.fasterxml.jackson.core.StreamReadCapability;

public class ShootBallsPID extends Command {

  private final Shooter s_Shooter;
  private final BallLift s_BallLift;

  private final Supplier<Double> distanceSupplier;

  // Optional fallback
  private double lastValidDistance = 0;

  public ShootBallsPID(
      Shooter shooter,
      BallLift balllift,
      Supplier<Double> distanceSupplier) {

    this.s_Shooter = shooter;
    this.s_BallLift = balllift;
    this.distanceSupplier = distanceSupplier;

    addRequirements(s_Shooter, s_BallLift);
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {

    // Get distance safely
    double distance = distanceSupplier.get();

    // Confirms distance command is received
    SmartDashboard.putNumber("ShooterPID/Active Distance", distance);

    // Basic validation (optional)
    if (distance > 0) {
      lastValidDistance = distance;
    } else {
      distance = lastValidDistance;
    }

    //Convert distance → RPM
    double targetRPM = distanceToRPM(distance);

    //Confirm PID value is updated
    SmartDashboard.putNumber("ShooterPID/Calculated RPM", targetRPM);

    // Set flywheel speed
    s_Shooter.SetFlyWheelSpeed(targetRPM);

    // Optional: feed balls when ready
    if (Math.abs(s_Shooter.getFlyWheelVelocity() - targetRPM) < 100) {
      s_BallLift.MoveLift(-0.9);
    } else {
      s_BallLift.MoveLift(0);
    }
  }

  @Override
  public void end(boolean interrupted) {
    s_BallLift.MoveLift(0);
    s_Shooter.MoveFlyWheel(0);
  }

  @Override
  public boolean isFinished() {
    return false;
  }

  // Your tuning function (replace with real mapping)
  private double distanceToRPM(double distance) {

    // Shooter function
    return 2000 + distance * 500;

    // Better later: interpolation table
  }
}