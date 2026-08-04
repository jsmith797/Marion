// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.AutoDriveForward;
import frc.robot.commands.AutoMoveClimb;
import frc.robot.commands.AutoMoveClimbShoot;
import frc.robot.commands.AutoShoot;
import frc.robot.commands.ClimberLower;
import frc.robot.commands.ClimberLowerunsafe;
import frc.robot.commands.ClimberRaise;
import frc.robot.commands.CloseHopper;
import frc.robot.commands.LiftIntake;
import frc.robot.commands.LowerIntake;
import frc.robot.commands.OpenHopper;
import frc.robot.commands.PassBalls;
import frc.robot.commands.ShootBalls;
import frc.robot.commands.ShootBallsPID;
import frc.robot.commands.SpinIndexer;
import frc.robot.commands.SpinVacumn;
import frc.robot.commands.SpinVacumnPID;
import frc.robot.commands.SpinVacumnrPID;
import frc.robot.commands.StandardDrive;
import frc.robot.commands.StandardTurret;
import frc.robot.commands.TurretPID;
import frc.robot.subsystems.BallLift;
import frc.robot.subsystems.Climber;
import frc.robot.subsystems.DriveTrain;
import frc.robot.subsystems.Hopper;
import frc.robot.subsystems.PhotonVision;
import frc.robot.subsystems.Shooter;
import frc.robot.subsystems.Spinner;
import frc.robot.subsystems.Turret;
import frc.robot.subsystems.Vacumn;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  //Controls
  public static CommandXboxController DriveController = new CommandXboxController(OperatorConstants.kDriverControllerPort);
  public static CommandXboxController ExtraController = new CommandXboxController(OperatorConstants.kExtraControllerPort);
  //subsystems
  private final Hopper s_Hopper = new Hopper();
  private final Vacumn s_Vacumn = new Vacumn();
  private final Shooter s_Shooter = new Shooter();
  private final DriveTrain s_DriveTrain = new DriveTrain();
  private final Climber s_Climber = new Climber();
  private final Spinner s_SpinIndexer = new Spinner();
  private final BallLift s_BallLift = new BallLift();
  private final Turret s_Turret = new Turret();

  private final PhotonVision s_PhotonVision = new PhotonVision();


  //commands
  private final StandardDrive c_StandardDrive = new StandardDrive(s_DriveTrain,()->DriveController.getLeftY(),()->DriveController.getRightX());
  private final OpenHopper c_OpenHopper = new OpenHopper(s_Hopper);
  private final CloseHopper c_CloseHopper = new CloseHopper(s_Hopper);
  private final LowerIntake c_LowerIntake = new LowerIntake(s_Vacumn,s_Hopper);
  private final LiftIntake c_LiftIntake = new LiftIntake(s_Vacumn,s_Hopper);
  private final StandardTurret c_TurnTurret = new StandardTurret(s_Turret, ()->ExtraController.getRightX());
  
 // private final ShootBalls  c_ShootBalls = new ShootBalls(s_Shooter,s_BallLift);
  private final ShootBallsPID c_ShootNear = new ShootBallsPID(s_Shooter, s_BallLift, s_PhotonVision::getDistanceToTarget);
  private final ShootBallsPID c_ShootMid = new ShootBallsPID(s_Shooter, s_BallLift, s_PhotonVision::getDistanceToTarget);
  private final ShootBallsPID c_ShootFar = new ShootBallsPID(s_Shooter, s_BallLift, s_PhotonVision::getDistanceToTarget);

  private final TurretPID c_TurretPID = new TurretPID(s_Turret, s_PhotonVision::getAzimuthToTarget);
  private final PassBalls c_PassBalls = new PassBalls(s_Shooter,s_BallLift);
  private final SpinVacumn c_SpinVacumn = new SpinVacumn(s_Vacumn,0.9);
  private final SpinIndexer c_SpinIndexer = new SpinIndexer(s_SpinIndexer, s_BallLift, ()->ExtraController.getRightTriggerAxis());
  //private final ClimberLower c_ClimberLower = new ClimberLower(s_Climber,s_Hopper,s_Vacumn);
  private final ClimberLowerunsafe c_ClimberLower = new ClimberLowerunsafe(s_Climber,s_Hopper,s_Vacumn);
  private final ClimberRaise c_ClimberRaise = new ClimberRaise(s_Climber,s_Hopper,s_Vacumn);
  private final SpinVacumnPID c_SpinVacumnPID  = new SpinVacumnPID(s_Vacumn);
  private final SpinVacumnrPID c_SpinVacumnrPID = new SpinVacumnrPID(s_Vacumn);

  //Button to Actions Mapping (Triggers)
  Trigger OpenHopperTriger = DriveController.b(); 
  Trigger CloseHopperTrigger = DriveController.x();  
  Trigger LowerIntakeTrigger = DriveController.a();  
  Trigger LiftIntakeTrigger = DriveController.y(); 
  Trigger VacumnTrigger = DriveController.rightBumper();
  
  //Trigger ShootBallTrigger = ExtraController.rightBumper();
  Trigger ShootNearTrigger = ExtraController.x();  
  Trigger ShootMidTrigger = ExtraController.y(); 
  Trigger ShootFarTrigger = ExtraController.b();
  Trigger IndexerTrigger = ExtraController.rightTrigger();
  //Trigger PassTrigger = ExtraController.leftBumper();
  Trigger LowerClimberTrigger = ExtraController.povDown();
  Trigger RaiseClimberTrigger = ExtraController.povUp();
  Trigger TurretTrigger = ExtraController.b();
  //tger SpinPIDTrigger = DriveController.rightBumper();
  Trigger SpinPIDrTrigger = DriveController.povDown();


  final SendableChooser<Command> m_AutoChooser = new SendableChooser<>();
  final Command c_DriveDistance = new AutoDriveForward(s_DriveTrain);
  final Command c_AutoMoveClimb = new AutoMoveClimb(s_DriveTrain, s_Climber);
  final Command c_AutoShoot = new AutoShoot(s_Shooter, s_BallLift,s_SpinIndexer);
  final Command c_AutoMoveClimbShoot = new AutoMoveClimbShoot(s_DriveTrain, s_Climber, s_Shooter, s_BallLift,s_SpinIndexer);

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    //Autonoumous
    m_AutoChooser.setDefaultOption("Drive Forward", c_DriveDistance);
    m_AutoChooser.addOption("Move Climb", c_AutoMoveClimb);
    //m_AutoChooser.addOption("Move", c_);
    m_AutoChooser.addOption("Shoot", c_AutoMoveClimbShoot);

    SmartDashboard.putData(m_AutoChooser);

    // Set default commands
    s_DriveTrain.setDefaultCommand(c_StandardDrive);
    s_Turret.setDefaultCommand(c_TurnTurret);
    s_SpinIndexer.setDefaultCommand(c_SpinIndexer);
    // Configure the trigger bindings

    s_PhotonVision.setSimPoseSupplier(s_DriveTrain::getPose);
    configureBindings();
      
  }

  /**
   * Use this method to define your trigger->command mappings. Triggers can be created via the
   * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
   * predicate, or via the named factories in {@link
   * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for {@link
   * CommandXboxController Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
   * PS4} controllers or {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
   * joysticks}.
   */
  private void configureBindings() {
    // Schedule `ExampleCommand` when `exampleCondition` changes to `true`
    //new Trigger(m_exampleSubsystem::exampleCondition)
    //    .onTrue(new ExampleCommand(m_exampleSubsystem));

    // Schedule `exampleMethodCommand` when the Xbox controller's B button is pressed,
    // cancelling on release.
    //m_driverController.b().whileTrue(m_exampleSubsystem.exampleMethodCommand());

    OpenHopperTriger.onTrue(c_OpenHopper);
    CloseHopperTrigger.onTrue(c_CloseHopper);
    LowerIntakeTrigger.onTrue(c_LowerIntake);
    LiftIntakeTrigger.whileTrue(c_LiftIntake);
    //ShootBallTrigger.whileTrue(c_ShootBalls);
    ShootNearTrigger.toggleOnTrue(c_ShootNear);
    ShootMidTrigger.toggleOnTrue(c_ShootMid);
    ShootFarTrigger.toggleOnTrue(c_ShootFar);
    TurretTrigger.toggleOnTrue(c_TurretPID);
    VacumnTrigger.whileTrue(c_SpinVacumn);
    //IndexerTrigger.whileTrue(c_SpinIndexer);
    RaiseClimberTrigger.whileTrue(c_ClimberRaise);
    LowerClimberTrigger.whileTrue(c_ClimberLower);
    //PassTrigger.whileTrue(c_PassBalls);
    //inPIDTrigger.whileTrue(c_SpinVacumnPID);
    SpinPIDrTrigger.whileTrue(c_SpinVacumnrPID);
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  
  public Command getAutonomousCommand() {
    // An example command will be run in autonomous
    return m_AutoChooser.getSelected();
    
  }


}
