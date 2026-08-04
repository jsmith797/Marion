// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.DriveTrain;

import edu.wpi.first.wpilibj2.command.Command;

public class AutoDriveForward extends Command {
    private final DriveTrain s_DriveTrain;   
    private boolean done = false;
    private double rotations = 6.57; //rotations per foot
    private double feet = 4.5;
    private double distance = rotations * feet;
    

    public AutoDriveForward (DriveTrain drive){
        this.s_DriveTrain = drive;
      
    
        addRequirements(s_DriveTrain);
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
        return done;
    }
}
