// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.DriveTrain;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;

public class AutoDriveForward2 extends Command {
    private final DriveTrain s_DriveTrain;   
    private boolean done = false;
    private double rotations = 6.57; //rotations per foot
    private double feet = 8.;
    private double distance = rotations * feet;
     private final Timer timer = new Timer();

    public AutoDriveForward2 (DriveTrain drive){
        this.s_DriveTrain = drive;
      
    
        addRequirements(s_DriveTrain);
    }

    @Override
    public void initialize(){
        timer.reset();
        timer.start();
    }

    @Override
    public void execute(){
        
        
        double traveled = Math.abs(s_DriveTrain.getEncoder());

        //layout.getClass(); // Does nothing, make warning go away :) caused crash
 
        //System.out.printf("Distance: %f, Traveled: %f\n",distance,traveled);
            if (traveled < distance) {
                s_DriveTrain.drive(0.3,0);
            } else {
                s_DriveTrain.drive(0,0);
                done=true;
                
        }
    }

    @Override
    public boolean isFinished(){
        if (done){ return true;
        }
        else {
        if (timer.get()>= 4) return true; else return false;
        }
    
    }
}
