package frc.robot.Subsystems.Elevator;

import java.util.function.Supplier;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ElevatorConstants;

public class Elevator extends SubsystemBase {
    
    // Define sparkmax motors
    SparkMax leaderMotor; 
    SparkMax followerMotor; 

    // Define sparkmax Encoders; 
    RelativeEncoder leaderEncoder; 

    // Define config
    SparkMaxConfig globalConfig; // applies to all motors
    SparkMaxConfig followerConfig; // only for follower motor.  

    // Define closed loop controller
    SparkClosedLoopController closedLoopController; // PID closed loop controller. 

    // Constructor
    public Elevator() { 

        // Initialize the motors. 
        leaderMotor = new SparkMax(ElevatorConstants.leaderMotorID, MotorType.kBrushless); 
        followerMotor = new SparkMax(ElevatorConstants.followerMotorID, MotorType.kBrushless);
        
        // Initialize the encoder. 
        leaderEncoder = leaderMotor.getEncoder(); // We only need 1 encoder because whatever the leader does the "follower" copies it. 
        
        // intialize the configurations
        globalConfig = new SparkMaxConfig(); 
        followerConfig = new SparkMaxConfig(); 

        // edit the configurations. 
        globalConfig.idleMode(IdleMode.kBrake); // whenever the motor isnt running brake it. 
        globalConfig.closedLoop
        .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
        .outputRange(-1, 1)
        .pid(ElevatorConstants.kP, ElevatorConstants.kI, ElevatorConstants.kD);

        // add the changes to the follower config
        followerConfig.apply(globalConfig)
        .follow(leaderMotor); // make it so it follows the leader motor. 

        // save the configurations to the motors. 
        leaderMotor.configure(globalConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        followerMotor.configure(followerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters); 
    }

    // periodic function runs around every 20ms over and over again, is useful to upload values for debugging purposes. 
    @Override
    public void periodic() {
        // display elevator values to smartDashboard
        SmartDashboard.putNumber("Leader Motor Encoder", leaderEncoder.getPosition()); 
        SmartDashboard.putNumber("Leader Motor Speed", leaderMotor.get()); 
        SmartDashboard.putNumber("Follower Motor Speed", followerMotor.get());
    }

    /**
     * This function should move the elevator up at a constant speed which is 50% of the max motor output. 
     * only the leader motor should have a value set because the follower motor
     * is already configured to copy it. 
     * Going up should be a positive value
     */
    public Command elevatorUp() { 
        return null; 
    }

    /**
     * This function should move the elevator down at a constant speed which is 50% of the max motor output. 
     * only the leader motor should have a value set because the follower motor
     * is already configured to copy it. 
     * Going down should be a negative value
     */
    public Command elevatorDown() { 
        return null; 
    }

    /**
     * This function should move the elevator either up or down depending on the speed value passed in. 
     * only the leader motor should have a value set because the follower motor
     * is already configured to copy it. 
     * @param speed
     */
    public Command elevatorManual(Supplier<Double> speed) { 
        return null; 
    }

    /**
     * This function's purpose is to stop all motors when called. 
     */
    public Command stopElevator() { 
        return null; 
    }

    /**
     * This function's purpose is to move the elevator at the position passed in.
     * This function should be using the closed loop controller to move the elevator to the setpoint. 
     * @param setpoint
     */
    public Command setSetpoint(double setpoint) { 
        return null; 
    }

}
