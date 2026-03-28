package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;

import edu.wpi.first.math.jni.ArmFeedforwardJNI;
import edu.wpi.first.util.WPICleaner;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.commands.Spongebob;

import static frc.robot.Constants.LemonConstant.*;

import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.RelativeEncoder;


public class LemonSubsystem extends SubsystemBase {
  private final DigitalInput m_LimitSwitch;
    private final SparkMax feederRoller;
    private final SparkMax intakeLauncherRoller;
    private final SparkMax launchermotor;
    private final SparkMax conveyer;
    private final SparkMax arm;
    private final SparkMax turret;
    //private RelativeEncoder encoder;

    public LemonSubsystem() {
      // create brushed motors for each of the motors on the launcher mechanism
      intakeLauncherRoller = new SparkMax(INTAKE_LAUNCHER_MOTOR_ID, MotorType.kBrushless);
      feederRoller = new SparkMax(FEEDER_MOTOR_ID, MotorType.kBrushless);
      launchermotor = new SparkMax(LAUNCHER_MOTOR_ID, MotorType.kBrushless);
      conveyer = new SparkMax(CONVEYER_MOTOR_ID, MotorType.kBrushless);
      arm = new SparkMax(ARM_MOTOR_ID, MotorType.kBrushless);
      turret = new SparkMax(TURRET_MOTOR_ID, MotorType.kBrushless);
      m_LimitSwitch = new DigitalInput(0);
      //encoder = turret.getEncoder();
      

      SmartDashboard.putNumber("Intaking intake roller value", INTAKING_INTAKE_VOLTAGE);
      SmartDashboard.putNumber("Intaking feeder roller value", FEEDER_VOLTAGE);
      SmartDashboard.putNumber("Launching feeder roller value", LAUNCHING_FEEDER_VOLTAGE);
      SmartDashboard.putNumber("Launching launcher roller value", LAUNCHING_LAUNCHER_VOLTAGE);
      SmartDashboard.putNumber("Spin-up feeder roller value", SPIN_UP_FEEDER_VOLTAGE);
      SmartDashboard.putNumber("Arm movement value", ARM_MOTOR_VOLTAGE);
      SmartDashboard.putNumber("Turret Movement Value", TURRET_MOTOR_VOLTAGE);
      SparkMaxConfig feederConfig = new SparkMaxConfig();
      feederConfig.smartCurrentLimit(FEEDER_MOTOR_CURRENT_LIMIT);
      feederRoller.configure(feederConfig, ResetMode.kResetSafeParameters,PersistMode.kPersistParameters);

 
      // create the configuration for the launcher roller, set a current limit, set
      // the motor to inverted so that positive values are used for both intaking and
      // launching, and apply the config to the controller
     // SparkMaxConfig launcherConfig = new SparkMaxConfig();
     // launcherConfig.inverted(true);
     // launcherConfig.smartCurrentLimit(LAUNCHER_MOTOR_CURRENT_LIMIT);
      //intakeLauncherRoller.configure(launcherConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }
    public void armDown() {
    arm
        .setVoltage(SmartDashboard.getNumber("Arm movement value", ARM_MOTOR_VOLTAGE));
  }
    public void armUp() {
    arm
        .setVoltage(-1 * SmartDashboard.getNumber("Arm movement value", ARM_MOTOR_VOLTAGE));
    }
  
  /* public void armBrake() {
    arm
      .set(-0.3);
  } */
//Feeder = Hopper, Intake = Intake/Shooter 
    public void intake() {
    //feederRoller.setVoltage(-1 * SmartDashboard.getNumber("Intaking feeder roller value", INTAKING_FEEDER_VOLTAGE));
    intakeLauncherRoller
        .setVoltage(SmartDashboard.getNumber("Intaking intake roller value", INTAKING_INTAKE_VOLTAGE));
  }
//Changing these values from positive to negative and visa versa will change direction of shooter motors
  public void eject() {
    feederRoller
        .setVoltage(-1 * SmartDashboard.getNumber("Intaking feeder roller value", FEEDER_VOLTAGE));
    intakeLauncherRoller
        .setVoltage(-1 * SmartDashboard.getNumber("Intaking launcher roller value", INTAKING_INTAKE_VOLTAGE));
  }

  public void launch() {
    feederRoller.setVoltage(FEEDER_VOLTAGE);
    conveyer.setVoltage(CONVEYER_VOLTAGE);
    //intakeLauncherRoller
       // .setVoltage(SmartDashboard.getNumber("Launching launcher roller value", LAUNCHING_LAUNCHER_VOLTAGE));
  }

  public void stopLaunch() {
    feederRoller.setVoltage(0);
    conveyer.setVoltage(0);
    //intakeLauncherRoller
       // .setVoltage(SmartDashboard.getNumber("Launching launcher roller value", LAUNCHING_LAUNCHER_VOLTAGE));
  }

  public void turretLeft() {
    turret
    .setVoltage(-1 * TURRET_MOTOR_VOLTAGE);
     
  }

  public void turretRight() {
    turret
    .setVoltage(TURRET_MOTOR_VOLTAGE);
  }
  double turretHomePose = 0;

  /*public void turretHome() {
    if (m_LimitSwitch.get()) {
        turret
        .setVoltage(TURRET_MOTOR_VOLTAGE);
        while (m_LimitSwitch.get()) {
        
      }
    
      turret.set(0);
    }
    turretHomePose = encoder.getPosition();
    
  } */
  /*public void turretAhead() {
    double currentPose = encoder.getPosition();

    if (currentPose - turretHomePose > ahead) {
      turret
        .setVoltage(TURRET_MOTOR_VOLTAGE);
        while  (encoder.getPosition() - turretHomePose == ahead) {
          
        }
        turret.set(0);
    }
    else {
      turret
        .setVoltage(-1 * TURRET_MOTOR_VOLTAGE);
        while  (encoder.getPosition() - turretHomePose == ahead) {
          
        }
        turret.set(0);
    }
  }*/

  public void stop() {
    feederRoller.set(0);
    intakeLauncherRoller.set(0);
    arm.set(0);
    turret.set(0);
  }

  public void spinUp() {
    //feederRoller
       // .setVoltage(SmartDashboard.getNumber("Spin-up feeder roller value", SPIN_UP_FEEDER_VOLTAGE));
    //intakeLauncherRoller
        //.setVoltage(SmartDashboard.getNumber("Launching launcher roller value", LAUNCHING_LAUNCHER_VOLTAGE));
      launchermotor.setVoltage(LAUNCHING_LAUNCHER_VOLTAGE);
  }

    public void spinDown() {
    //feederRoller
       // .setVoltage(SmartDashboard.getNumber("Spin-up feeder roller value", SPIN_UP_FEEDER_VOLTAGE));
    //intakeLauncherRoller
        //.setVoltage(SmartDashboard.getNumber("Launching launcher roller value", LAUNCHING_LAUNCHER_VOLTAGE));
      launchermotor.setVoltage(0);
  }


  public Command spinUpCommand() {
    return this.run(() -> spinUp());
  }

  public Command spinDownCommand() {
    return this.run(() -> spinDown());
  }

  public Command launchCommand() {
    return this.run(() -> launch());
  }

  public Command turretHomeCommand() {
    return new Spongebob(turret, m_LimitSwitch);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  /*public void setMotorSpeed(double speed) {
    if (speed > 0) {
      //if (m_LimitSwitch.get()) {
        // We are going up and top limit is tripped so stop
        turret
        .set(0);
      } else {
        // We are going up but top limit is not tripped so go at commanded speed
        turret
        .setVoltage(SmartDashboard.getNumber("Turret Movement Value", TURRET_MOTOR_VOLTAGE));
      }
    }*/
  }
