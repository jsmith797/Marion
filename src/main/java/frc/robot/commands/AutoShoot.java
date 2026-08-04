// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.BallLift;
import frc.robot.subsystems.Shooter;
import frc.robot.subsystems.Spinner;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;

public class AutoShoot extends Command {
    private final Shooter s_Shooter;  
    private final BallLift s_BallLift; 
    private final Spinner s_SpinIndexer;
    private final Timer timer = new Timer();
    
    public AutoShoot (Shooter shooter,BallLift balllift, Spinner spindexer){
        this.s_Shooter = shooter;
        this.s_BallLift = balllift;
        this.s_SpinIndexer= spindexer;
        addRequirements(s_Shooter,s_BallLift,s_SpinIndexer);
    }

    @Override
    public void initialize(){
        timer.reset();
        timer.start();
    }
    @Override
    public void execute(){
        
        s_Shooter.SetFlyWheelSpeed(-1300);
        s_BallLift.MoveLift(-0.9);
        if (s_Shooter.getFlyWheelVelocity()>=950) {
            s_SpinIndexer.MoveIndexer(.9);
        }
    }

    @Override
    public void end(boolean interrupted){
        s_BallLift.MoveLift(0);
        s_Shooter.SetFlyWheelSpeed(0);
        s_SpinIndexer.MoveIndexer(0);
    }


    @Override
    public boolean isFinished(){
        if (timer.get()>= 5) return true; else return false;
    }
}
