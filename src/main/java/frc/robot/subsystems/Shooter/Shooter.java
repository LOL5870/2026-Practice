package frc.robot.Subsystems.Shooter;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ShooterConstants;


public class Shooter extends SubsystemBase{

    SparkMax motor;

    public Shooter() { 
        motor = new SparkMax(ShooterConstants.motorID, MotorType.kBrushless); 
    }

    // periodic function runs around every 20ms over and over again, is useful to upload values for debugging purposes. 
    @Override
    public void periodic() {
        // display shooter values to SmartDashboard
        SmartDashboard.putNumber("Shooter Motor speed", motor.get()); 
    }

    /**
     * The purpose of this function is to spin the motor at a constant speed 
     * which is 10% of the max output to intake the note. 
     * The motor speed should be negative(-). 
     */
    public Command intakeNote() { 
        return null; 
    }

    /**
     * The purpose of this function is to spin the motor at a constant speed 
     * which is 10% of the max output to shoot the note back out. 
     * The motor speed should be positive(+). 
     */
    public Command shootNote() { 
        return null; 
    }

    /**
     * This function's purpose is to stop all motors when called. 
     */
    public Command stopMotor() { 
        return null; 
    }


}
