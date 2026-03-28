package frc.robot.commands;

import static frc.robot.Constants.LemonConstant.TURRET_MOTOR_ID;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
//import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.motorcontrol.Spark;
import edu.wpi.first.wpilibj2.command.Command;

import frc.robot.Constants;

public class Spongebob extends Command {
    final double TURRET_MOTOR_VOLTAGE = 1.75;
        private final SparkMax turret;
        private RelativeEncoder encoder;
         

        
        private final DigitalInput m_LimitSwitch;
        private double turretHomePose = 0;
    
    
    public Spongebob(SparkMax turret, DigitalInput m_LimitSwitch) {
        this.turret = turret;
        this.m_LimitSwitch = m_LimitSwitch;
        encoder = turret.getEncoder();  
    }

    @Override
    public void initialize() {
        // TODO Auto-generated method stub
        super.initialize();
    }    

    @Override
    public void execute() {
        // TODO Auto-generated method stub
        super.execute();
        if (m_LimitSwitch.get()) {
        turret
        .setVoltage(TURRET_MOTOR_VOLTAGE);
        while (m_LimitSwitch.get()) {

      }
    }
    }
    @Override
    public void end(boolean interrupted) {
        // TODO Auto-generated method stub
        super.end(interrupted);
        turret.set(0);
      turretHomePose = encoder.getPosition();
    }

    @Override
    public boolean isFinished() {
        // TODO Auto-generated method stub
        return super.isFinished();
    }
}
