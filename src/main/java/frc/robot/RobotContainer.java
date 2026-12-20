// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.Filesystem;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Subsystems.Elevator.Elevator;
import frc.robot.Subsystems.Shooter.Shooter;
import frc.robot.Subsystems.SwerveDrive.SwerveSubsystem;
import swervelib.SwerveInputStream;
import java.io.File;

public class RobotContainer {

  final CommandXboxController driverXbox = new CommandXboxController(0);
  final CommandXboxController opXbox = new CommandXboxController(1);
 

  // Swerve Initialization
  public final SwerveSubsystem swerveSubsystem = new SwerveSubsystem(new File(Filesystem.getDeployDirectory(),
      "swerve"));

  private SendableChooser<Command> sendableChooser = new SendableChooser<>();

  SwerveInputStream driveAngularVelocity = SwerveInputStream.of(swerveSubsystem.getSwerveDrive(),
      () -> driverXbox.getLeftY() * -1,
      () -> driverXbox.getLeftX() * -1)
      .withControllerRotationAxis(driverXbox::getRightX)
      .deadband(0.1)
      .scaleTranslation(.60)
      .allianceRelativeControl(true);
    

  public RobotContainer() {

    configureBindings();

    DriverStation.silenceJoystickConnectionWarning(true); // Get rid of controller error
  }

  private void configureBindings() {

    // Setup swervedrive command
    Command driveFieldOrientedAnglularVelocity = swerveSubsystem.driveFieldOriented(driveAngularVelocity);
    swerveSubsystem.setDefaultCommand(driveFieldOrientedAnglularVelocity);

    // Reset gyro
    driverXbox.start().onTrue(new InstantCommand(() -> swerveSubsystem.zeroGyro()));

    // ================== Elevator Controls ================== 
    // WHILE pressing LEFT BUMPER on the DRIVER controller the elevator should go down at a constant speed. 

    // WHILE pressing RIGHT BUMPER on the DRIVER controller the elevator should go up at a constant speed.

    // The RIGHT TRIGGER on the OPERATOR controller should be used to move the elevator UP at variable speed. 
    // (The speed should be taken directly from the trigger axis).
    // (ie pressing trigger half way down should be 50%, pressing trigger all the way down should be 100%). 

    // The LEFT TRIGGER on the OPERATOR controller should be used to move the elevator DOWN at variable speed. 

    // WHILE pressing POV UP on the OPERATOR controller the elevator should move to ENCODER POSITION 100. 

    // WHILE pressing POV DOWN on the OPERATOR controller the elevator should move to ENCODER POSITION 25. 

    // ================== Shooter Controls ================== 
    // WHILE pressing LEFT BUMPER the on the OPERATOR controller shooter should intake the note. 

    // WHILE pressing RIGHT BUMPER on the OPERATOR controller shooter should shoot the note. 

  }


  public Command getAutonomousCommand() {
    return sendableChooser.getSelected();
  }
  
}
