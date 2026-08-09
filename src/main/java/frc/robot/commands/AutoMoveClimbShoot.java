// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.subsystems.BallLift;
import frc.robot.subsystems.Climber;
import frc.robot.subsystems.DriveTrain;
import frc.robot.subsystems.Shooter;
import frc.robot.subsystems.Spinner;

public class AutoMoveClimbShoot extends SequentialCommandGroup {

    int counter =0;
  
  /** Creates a new Auto_Shoot_Move. */
  public AutoMoveClimbShoot(DriveTrain s_DriveTrain, Climber s_Climber, Shooter s_Shooter, BallLift s_BallLift, Spinner s_Spinner) {
    // Add your commands in the addCommands() call, e.g.
    // addCommands(new FooCommand(), new BarCommand());
   // while (counter<5000) {  wait(1000,0); counter=6000;}
      //Timer.delay(10);
      addCommands(
        //new WaitUntilCommand(1),
        new AutoDriveForward(s_DriveTrain),
        new ParallelCommandGroup(
            new AutoClimbRaise(s_Climber),
            new AutoShoot(s_Shooter,s_BallLift,s_Spinner)
            ),
        new AutoDriveForward2(s_DriveTrain),
        new AutoClimbLower(s_Climber)
      );
    
  }

   // Called when the command is initially scheduled.
 
}
