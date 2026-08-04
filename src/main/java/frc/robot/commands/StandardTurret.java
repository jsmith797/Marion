// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.Turret;

import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;

/** An example command that uses an example subsystem. */
public class StandardTurret extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final Turret s_Turret;
  private DoubleSupplier local_turnspeed;

  public StandardTurret (Turret turret, DoubleSupplier speed){
    this.s_Turret=turret;
    this.local_turnspeed=speed;

    addRequirements(s_Turret);
  }

 

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    double turnspeed,position;

    turnspeed = local_turnspeed.getAsDouble();
    position = s_Turret.getTurretEncoder();
    SmartDashboard.putNumber("turnspeed",turnspeed);
    if ((turnspeed <=0) && (position > -27.0)){
      s_Turret.MoveTurret(turnspeed*0.25);
    } 
    else { 
      if ((turnspeed>=0) && (position<16.0)) {
        s_Turret.MoveTurret(turnspeed*0.25);
      } 
      else s_Turret.MoveTurret(0);
      
    }

    if (s_Turret.TurretCentered()) { s_Turret.resetEncoder();}
        
    
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    s_Turret.MoveTurret(0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
