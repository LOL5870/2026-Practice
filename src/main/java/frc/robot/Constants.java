// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.util.Units;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide
 * numerical or boolean constants. This
 * class should not be used for any other purpose. All constants should be
 * declared globally (i.e. public static). Do
 * not put anything functional in this class.
 *
 * <p>
 * It is advised to statically import this class (or one of its inner classes)
 * wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {

  public static boolean rpmReached = false;

  public static final double MAX_SPEED = Units.feetToMeters(14.5);

  public static final class DrivebaseConstants {
    public static final double WHEEL_LOCK_TIME = 10; // seconds
  }

  public static final class ElevatorConstants {
    public static final int leaderMotorID = 10; // left motor 
    public static final int followerMotorID = 11; // right motor. 
    public static final double kP = 0; 
    public static final double kI = 0; 
    public static final double kD = 0; 
  }

  public static final class ShooterConstants { 
    public static final int motorID = 12;  
  }


}