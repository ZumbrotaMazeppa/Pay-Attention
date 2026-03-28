/*package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.ClosedLoopConfig;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.config.MAXMotionConfig.MAXMotionPositionMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.RelativeEncoder;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.Timer;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.Mechanism2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.Constants.OperatorConstants;
import swervelib.parser.json.MotorConfigInt;

public class Grabbe extends SubsystemBase { 
    private  SparkMax m_motor1 = new SparkMax(15, MotorType.kBrushless);
    private  SparkMax m_motor2 = new SparkMax(13, MotorType.kBrushless);
    
public void setSpeed(double speed) {
  m_motor1.set(speed);
  m_motor2.set(speed);
}

public void intake(){
  m_motor1.set(-0.6);
  m_motor2.set(0.6);
}
public void outtake(){
  m_motor1.set(0.6);
  m_motor2.set(-0.6);
}
public void stop(){
  m_motor1.set(0);
  m_motor2.set(0);
}



    
    private final SparkClosedLoopController m_controller = m_motor1.getClosedLoopController();
    private final RelativeEncoder           m_encoder    = m_motor1.getEncoder();
 // This gearbox represents a gearbox containing 1 Neo
 private final DCMotor m_grabgearbox = DCMotor.getNEO(1);
 private DigitalInput limitSwitch;

 // Simulation classes help us simulate what's going on, including gravity.
 
 // Create a Mechanism2d visualization of the elevator
 private final Mechanism2d         m_mech2d         = new Mechanism2d(20, 12);
 
         //@return 
         
   {
     SparkMaxConfig config = new SparkMaxConfig();
     config.encoder
         .positionConversionFactor(1) // Converts Rotations to Meters
         .velocityConversionFactor(100); // Converts RPM to MPS
     config.closedLoop
         .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
         .pid(.1, 0, .02)
         .maxMotion
         .maxVelocity(10)
         .maxAcceleration(9)
         .positionMode(MAXMotionPositionMode.kMAXMotionTrapezoidal)
         .allowedClosedLoopError(0.01);
     m_motor1.configure(config, ResetMode.kNoResetSafeParameters, PersistMode.kPersistParameters);
 
     // Publish Mechanism2d to SmartDashboard
     // To view the Elevator visualization, select Network Tables -> SmartDashboard -> Elevator Sim
     SmartDashboard.putData("Grab Sim", m_mech2d);
   }

  /*
   private int DigitalInput(int i) {
     limitSwitch = new DigitalInput(2);
     throw new UnsupportedOperationException("Unimplemented method 'DigitalInput'");
   }
 
  //Run control loop to reach and maintain goal.
  
  // @param goal the position to maintain

   public void reachGoal(double goal)
   {
   m_controller.setReference(goal,
                             ControlType.kPosition,
                             ClosedLoopSlot.kSlot0);
  }


  // Get the height in meters.
  // @return Height in meters

   public double getHeight()
   {
   return m_encoder.getPosition();
   }

 
  // @param height    Height in Meters
  // @param tolerance Tolerance in meters.
  // @return {@link Trigger}

 public Trigger atHeight(double height, double tolerance)
 {
   return new Trigger(() -> MathUtil.isNear(height,
                                            getHeight(),
                                            tolerance));
 }

  // Set the goal of the elevator
  // @param goal Goal in meters
  // @return {@link edu.wpi.first.wpilibj2.command.Command}
 
 public Command setGoal(double goal)
 {
   return run(() -> reachGoal(goal));
 }

 public void holdtop(){
   reachGoal(getHeight());
 }

 */

  
  
       
    