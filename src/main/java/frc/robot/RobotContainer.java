// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.auto.NamedCommands;
import com.revrobotics.spark.config.LimitSwitchConfig;
import edu.wpi.first.wpilibj.DigitalInput;

import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.wpilibj.motorcontrol.PWMVictorSPX;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandJoystick;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.Constants.OperatorConstants;
import frc.robot.subsystems.LemonSubsystem;
import frc.robot.commands.Spongebob;
//import frc.robot.subsystems.ElevatorSubsystem;
//import frc.robot.subsystems.Grabbe;
import frc.robot.subsystems.SwerveSubsystem;
//import frc.robot.subsystems.Wrist;
import swervelib.SwerveInputStream;

//import frc.robot.subsystems.corral;
/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * su bsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  final static LemonSubsystem m_LemonSubsystem = new LemonSubsystem();

 private SendableChooser<Command> autoChooser = new SendableChooser<>();
  //private final ElevatorSubsystem elevator = new ElevatorSubsystem();
  //private final Grabbe grabber = new Grabbe();
  //private final Wrist wrist = new Wrist();
  //private final LED led = new LED();
 
    // The robot's subsystems and commands are defined here...
    private final SwerveSubsystem drivebase = new SwerveSubsystem();
    // Replace with CommandPS4Controller or CommandJoystick if needed
    public final CommandXboxController m_driverController =
        new CommandXboxController(OperatorConstants.kDriverControllerPort);
    private final CommandXboxController m_operatorController =
        new CommandXboxController(OperatorConstants.kopControllerPort);
    
    /** The container for the robot. Contains subsystems, OI devices, and commands. */
    public RobotContainer() {
      configureBindings();
     
      // Configure the trigger bindings
      DriverStation.silenceJoystickConnectionWarning(true);
      //configureBindings();
      drivebase.setDefaultCommand(!RobotBase.isSimulation() ? driveFieldOrientedAngularVelocity : driveFieldOrientedDirectAngleSim);
      NamedCommands.registerCommand("test", Commands.print("Hello World"));
    
    autoChooser = AutoBuilder.buildAutoChooser();
 
   // Another option that allows you to specify the default auto by its name
   // autoChooser = AutoBuilder.buildAutoChooser("My Default Auto");
 
   SmartDashboard.putData("Auto Chooser", autoChooser);
 }
 // The real world (whats that?)
   SwerveInputStream driveAngularVelocity = SwerveInputStream.of(drivebase.getSwerveDrive(),
                                                                 () -> m_driverController.getLeftY() * drivebase.Speed,
                                                                () -> m_driverController.getLeftX() * drivebase.Speed)
                                                                .withControllerRotationAxis(() -> m_driverController.getRightX() * -1 * drivebase.Speed)
                                                                .deadband(OperatorConstants.DEADBAND)
                                                                .scaleTranslation(0.8)
                                                                .allianceRelativeControl(true);

  SwerveInputStream driveDirectAngle = driveAngularVelocity.copy().withControllerHeadingAxis(m_driverController::getRightX,
                                                                                             m_driverController::getRightY)
                                                                                             .headingWhile(true);

  Command driveFieldOrientedDriectAngle = drivebase.driveFieldOriented(driveDirectAngle);

  Command driveFieldOrientedAngularVelocity = drivebase.driveFieldOriented(driveAngularVelocity);

//Non reality code

  SwerveInputStream driveAngularVelocitySim = SwerveInputStream.of(drivebase.getSwerveDrive(),
                                                                   () -> -m_driverController.getLeftY()* drivebase.Speed,
                                                                   () -> -m_driverController.getLeftX()* drivebase.Speed)
                                                               .withControllerRotationAxis(() -> m_driverController.getRawAxis(2))
                                                               .deadband(OperatorConstants.DEADBAND)
                                                               .scaleTranslation(0.8)
                                                               .allianceRelativeControl(true);
  // Derive the heading axis with math!
  SwerveInputStream driveDirectAngleSim     = driveAngularVelocitySim.copy()
                                                                     .withControllerHeadingAxis(() -> Math.sin(
                                                                                                    m_driverController.getRawAxis(2) * Math.PI) * (Math.PI * 2),
                                                                                                () -> Math.cos(
                                                                                                    m_driverController.getRawAxis(2) * Math.PI) *
                                                                                                      (Math.PI * 2))
                                                                     .headingWhile(true);

  Command driveFieldOrientedDirectAngleSim = drivebase.driveFieldOriented(driveDirectAngleSim);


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
    m_driverController.leftBumper()
        .onTrue(Commands.runOnce(m_LemonSubsystem::eject));
    m_driverController.leftBumper()
        .onFalse(Commands.runOnce(m_LemonSubsystem::stop));
    m_driverController.rightBumper()
        .onTrue(Commands.runOnce(m_LemonSubsystem::intake));
    m_driverController.rightBumper().onFalse(Commands.runOnce(m_LemonSubsystem::stop));
    m_operatorController.rightTrigger()
        .onTrue(Commands.runOnce(m_LemonSubsystem::spinUp));
    m_operatorController.b().onTrue(Commands.runOnce(m_LemonSubsystem::spinDown));
    m_operatorController.rightBumper()
        .onTrue(Commands.runOnce(m_LemonSubsystem::launch));
    m_operatorController.rightBumper().onFalse(Commands.runOnce(m_LemonSubsystem::stopLaunch));

    m_operatorController.leftTrigger().onTrue(Commands.runOnce(m_LemonSubsystem::armDown));
    m_operatorController.leftTrigger().onFalse(Commands.runOnce(m_LemonSubsystem::stop));
    m_operatorController.leftBumper().onTrue(Commands.runOnce(m_LemonSubsystem::armUp));
    m_operatorController.leftBumper().onFalse(Commands.runOnce(m_LemonSubsystem::stop));

    m_operatorController.povLeft().onTrue(Commands.runOnce(m_LemonSubsystem::turretLeft));
    m_operatorController.povLeft().onFalse(Commands.runOnce(m_LemonSubsystem::stop));
    m_operatorController.povRight().onTrue(Commands.runOnce(m_LemonSubsystem::turretRight));
    m_operatorController.povRight().onFalse(Commands.runOnce(m_LemonSubsystem::stop)); 

   m_operatorController.y().onTrue(m_LemonSubsystem.turretHomeCommand());
   
    
    //m_operatorController.y().onFalse(Commands.runOnce(m_LemonSubsystem::stop));
    //m_operatorController.x().onTrue(Commands.runOnce(m_LemonSubsystem::turretAhead));

    
    //DigitalInput.LimitSwitch.onTrue(Commands.runOnce(m_LemonSubsystem::turretBrake));

    // While the right bumper on the operator controller is held, spin up for 
    // second, then launch fuel. When the button is released, stop.
    
        /* m_opperatorController.button(12).onFalse((Commands.runOnce(wrist::zero)));
       
        m_driverController.b().onTrue((Commands.runOnce(drivebase::slow)));
        m_driverController.x().onTrue((Commands.runOnce(drivebase::speed)));

        m_driverController.leftTrigger().onTrue(Commands.runOnce(grabber::intake));
        m_driverController.rightTrigger().onTrue(Commands.runOnce(grabber::outtake));
        m_driverController.leftTrigger().onFalse(Commands.runOnce(grabber::stop));
        m_driverController.rightTrigger().onFalse(Commands.runOnce(grabber::stop));
        //m_driverController.rightTrigger().onFalse(Commands.runOnce(grabber::holdtop));

        //Elevator subcontrol
        m_opperatorController.button(11).onTrue(Commands.runOnce(elevator::zero));
          //Zero Encoder
        //m_opperatorController.button(10).whileTrue(elevator.setGoal(30));
          //Proccesor = 80
        m_opperatorController.button(5).whileTrue(elevator.setGoal(690));
          //Max Hight = 695
        m_opperatorController.button(9).whileTrue(elevator.setGoal(5));
          //Max Low = 5 
        m_opperatorController.button(7).whileTrue(elevator.setGoal(255)); // L2
          //move to L2 = 320
        m_opperatorController.button(8).whileTrue(elevator.setGoal(435)); //L3
          //move to L2 = 500
        m_driverController.povUp().onTrue(Commands.runOnce(elevator::up));
        m_driverController.povDown().onTrue(Commands.runOnce(elevator::down));
        m_driverController.povUp().onFalse(Commands.runOnce(elevator::stop));
        m_driverController.povDown().onFalse(Commands.runOnce(elevator::stop));

        //Wrist subcontrol 

        m_driverController.rightBumper().onTrue(Commands.runOnce(wrist::forwards));
        m_driverController.leftBumper().onTrue(Commands.runOnce(wrist::backwards));
        m_driverController.rightBumper().onFalse(Commands.runOnce(wrist::stop));
        m_driverController.rightBumper().onFalse(Commands.runOnce(wrist::hold));
        m_driverController.leftBumper().onFalse(Commands.runOnce(wrist::stop));
        m_driverController.leftBumper().onFalse(Commands.runOnce(wrist::hold));
        
       // m_driverController.y().onTrue(Commands.run(led::red));
       // m_driverController.x().onTrue(Commands.run(led::blue));*/
    // Schedule `exampleMethodCommand` when the Xbox controller's B button is pressed,
    // cancelling on release. */
  } 

  /**
    new Trigger(m_exampleSubsystem::exampleCondition)
        .onTrue(new ExampleCommand(m_exampleSubsystem));

        m_driverController.button(17).whileTrue( //True lazy button
          drivebase.driveToPose(//Coral side 1
          new Pose2d(new Translation2d(Meter.of(3.4),Meter.of(5.1)), Rotation2d.fromDegrees(-50)))
        .andThen(
          drivebase.driveToPose(//Human Player station
          new Pose2d(new Translation2d(Meter.of(1),Meter.of(7)), Rotation2d.fromDegrees(130)))
        ).andThen(
          drivebase.driveToPose(//Set point
          new Pose2d(new Translation2d(Meter.of(4.3), Meter.of(6.3)), Rotation2d.fromDegrees(-50)))
        ).andThen(
          drivebase.driveToPose( //Coral side 2
          new Pose2d(new Translation2d(Meter.of(5.2), Meter.of(5.2)), Rotation2d.fromDegrees(-120)))
         ).andThen(
          drivebase.driveToPose(//Set point
          new Pose2d(new Translation2d(Meter.of(4.3), Meter.of(6.3)), Rotation2d.fromDegrees(130)))
        ).andThen(
          drivebase.driveToPose(//Human Player station
          new Pose2d(new Translation2d(Meter.of(1), Meter.of(7)), Rotation2d.fromDegrees(130)))
        ).andThen (
          drivebase.driveToPose(//Set point
          new Pose2d(new Translation2d(Meter.of(6.5), Meter.of(5.6)), Rotation2d.fromDegrees(130)))
        ).andThen(//Coral side 3
          drivebase.driveToPose(new Pose2d(new Translation2d(Meter.of(6.1), Meter.of(4)), Rotation2d.fromDegrees(180)))
        )

        );

        m_driverController.button(10).whileTrue(drivebase.sysIdDriveMotorCommand());
        m_driverController.button(9).whileTrue(drivebase.driveToPose(new Pose2d(new Translation2d
                                                                                (Meter.of(3),
                                                                                Meter.of(4)),
                                                                          Rotation2d.fromDegrees(-180))));  
                                                                                              
        m_driverController.button(8).whileTrue(drivebase.driveToPose(new Pose2d(new Translation2d
                                                                                (Meter.of(5),
                                                                                Meter.of(3)),
                                                                        Rotation2d.fromDegrees(0))));
                                                                        
         m_driverController.button(7).whileTrue(drivebase.driveToPose(new Pose2d(new Translation2d
                                                                        (Meter.of(3.5),
                                                                        Meter.of(2.5)),
                                                                Rotation2d.fromDegrees(125))));

        m_driverController.button(6).whileTrue(drivebase.driveToPose(new Pose2d(new Translation2d
                                                                                (Meter.of(5),
                                                                                Meter.of(3)),
                                                                        Rotation2d.fromDegrees(-50))));

         m_driverController.button(5).whileTrue(drivebase.driveToPose(new Pose2d(new Translation2d
                                                                        (Meter.of(6.1),
                                                                        Meter.of(4)),
                                                                Rotation2d.fromDegrees(180))));

        m_driverController.button(4).whileTrue(drivebase.driveToPose(new Pose2d(new Translation2d
                                                                                (Meter.of(5.2),
                                                                                Meter.of(5.2)),
                                                                        Rotation2d.fromDegrees(-120))));


        m_driverController.button(3).whileTrue(drivebase.driveToPose(new Pose2d(new Translation2d
                                                                                (Meter.of(3.3),
                                                                                Meter.of(5.3)),
                                                                        Rotation2d.fromDegrees(-50))));
        //Processor
        m_driverController.button(2).whileTrue(drivebase.driveToPose(new Pose2d(new Translation2d
                                                                                (Meter.of(11.5),
                                                                                Meter.of(7.5)),
                                                                        Rotation2d.fromDegrees(90))));  
        //Human Playerstation                                                                                
        m_driverController.button(1).whileTrue(drivebase.driveToPose(new Pose2d(new Translation2d
                                                                                (Meter.of(1),
                                                                                Meter.of(7)),
                                                                          Rotation2d.fromDegrees(130))));  
                                                                                
            // Schedule `exampleMethodCommand` when the Xbox controller's B button is pressed,
            // cancelling on release.

                  */
   /* 
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
  */
  public Command getAutonomousCommand() {
    return autoChooser.getSelected();
  }
  

  }


 



