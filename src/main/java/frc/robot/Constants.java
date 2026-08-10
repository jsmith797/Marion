// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.apriltag.AprilTagFieldLayout;
import edu.wpi.first.apriltag.AprilTagFields;
import edu.wpi.first.math.Matrix;
import edu.wpi.first.math.VecBuilder;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Transform3d;
import edu.wpi.first.math.geometry.Translation3d;
import edu.wpi.first.math.numbers.N1;
import edu.wpi.first.math.numbers.N3;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
    public static final int kExtraControllerPort=1;
  }

  public static class DriveTrainConstants {
    
  }

  public static class VacumnConstants {
    
    public static final int kLiftPositionChannel = 2;

  }

  public static class ShooterConstants {
    

    public static final double kFlyWheelP = 0.2;
    public static final double kFlyWheelI = 0.002;
    public static final double kFlyWheelD = 0.0;

    public static final double kTurretP = 0.2;
    public static final double kTurretI = 0.002;
    public static final double kTurretD = 0.0;

    public static final int kTurretCenterChannel = 1;

  }

  public static class HopperConstants {
   
    public static final int kHopperPositionChannel = 3;

  }

  public static class CurrentConstants {
    public static final int kClimberMaxCurrent = 20;
    public static final int kBallLiftMaxCurrent = 50;
    public static final int kHopperMaxCurrent = 20;
    public static final int kTurretMaxCurrent = 20;
    public static final int kFlyWheelMaxcurrent = 50;
    public static final int kDriveTrainMaxCurrent = 60;
    public static final int kIntakeLiftMaxCurrent = 30;
    public static final int kIntakeSpinMaxCurrent = 50;
    public static final int kIndexerMaxCurrent = 40;
  }

  public static class CanConstants {
    
    public static final int kTurretCanID = 1;
    public static final int kVacuum2CanID = 3; //missing
    public static final int kRightFrontCanID = 4; //drivetrain
    public static final int kLiftCanID = 5;
    public static final int kFlyWheel2CanID = 6;
    public static final int kFlyWheel1CanID = 7;
    public static final int kHopperCanID = 8;
    public static final int kExtraIndexerCanID=9;
    public static final int kIndexerCanID = 11;
    public static final int kClimbCanID = 15;
    public static final int kLeftFrontCanID = 16; //drivetrain
    public static final int kLeftRearCanID = 17; //drivetrain
    public static final int kVacuum1CanID = 18;
    public static final int kRightRearCanID = 19; //drivetrain
    public static final int kIntakeLiftID = 20;     //missing
    
    
    
  }
  public static class Vision {
        public static final String kCameraName = "Arducam_OV9782_USB_Camera";
        // Cam mounted facing forward, half a meter forward of center, half a meter up from center.
        public static final Transform3d kRobotToCam =
                new Transform3d(new Translation3d(0.0, 0.0, 0.736), new Rotation3d(0, 0, 0));

        // The layout of the AprilTags on the field
        public static final AprilTagFieldLayout kTagLayout =
                AprilTagFieldLayout.loadField(AprilTagFields.kDefaultField);

        // The standard deviations of our vision estimated poses, which affect correction rate
        // (Fake values. Experiment and determine estimation noise on an actual robot.)
        public static final Matrix<N3, N1> kSingleTagStdDevs = VecBuilder.fill(4, 4, 8);
        public static final Matrix<N3, N1> kMultiTagStdDevs = VecBuilder.fill(0.5, 0.5, 1);
    }
}
