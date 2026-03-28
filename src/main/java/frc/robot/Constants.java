// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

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
    public static final int kopControllerPort = 1;
    public static final int kDriverControllerPort = 0;
    public static final double DEADBAND = 0.1;
    public static double MaxSpeed = 3; // Normal maximum speed

  }
  
  //public static double maxSpeed = m_normalMaxSpeed;
  /**  2-22-25 A.S. make many diffirent speed of the "maxSpeed"
  public static double m_normalMaxSpeed = 4.5; // Normal maximum spee
  public static double m_reducedMaxSpeed = 0.1;
  public static double maxSpeed = m_normalMaxSpeed;
 
  public static double maxSpeed = 4.5; // Default to normal speed {
          public final CommandXboxController m_driverController =
         new CommandXboxController(OperatorConstants.kDriverControllerPort);{
          if (m_driverController.leftBumper()) {
               maxSpeed = m_reducedMaxSpeed;{ // If bumper is pressed, use reduced speed */ 
               public static final class LemonConstant {
    // Motor controller IDs for Fuel Mechanism motors
    public static final int FEEDER_MOTOR_ID = 15;
    public static final int CONVEYER_MOTOR_ID = 13;
    public static final int INTAKE_LAUNCHER_MOTOR_ID = 17;
    public static final int LAUNCHER_MOTOR_ID = 14;
    public static final int ARM_MOTOR_ID = 18;
    public static final int TURRET_MOTOR_ID = 16;
    // Current limit and nominal voltage for fuel mechanism motors.
    public static final int FEEDER_MOTOR_CURRENT_LIMIT = 60;
    public static final int LAUNCHER_MOTOR_CURRENT_LIMIT = 60;
    public static final int CONVEYER_MOTOR_CURRENT_LIMIT = 60;
    public static final int INTAKE_MOTOR_CURRENT_LIMIT = 60;
    
    public static final double FEEDER_VOLTAGE = 6;
    public static final double CONVEYER_VOLTAGE = -4;
    public static final double INTAKING_INTAKE_VOLTAGE = -7;
    public static final double LAUNCHING_FEEDER_VOLTAGE = 9;
    public static final double LAUNCHING_LAUNCHER_VOLTAGE = -12;
    public static final double SPIN_UP_FEEDER_VOLTAGE = -6;
    public static final double SPIN_UP_SECONDS = 0.5;
    public static final double ARM_MOTOR_VOLTAGE = 2;
    public static final double TURRET_MOTOR_VOLTAGE = 1.75;

    public static final double ahead = 1000;
  }    
}