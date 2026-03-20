// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandJoystick;
import edu.wpi.first.wpilibj2.command.button.Trigger;

import static frc.robot.Constants.OperatorConstants.*;
import static frc.robot.Constants.FuelConstants.*;
import frc.robot.commands.Autos;
import frc.robot.subsystems.CANDriveSubsystem;
import frc.robot.subsystems.CANFuelSubsystem;

/**
 * This class is where the bulk of the robot should be declared. Since
 * Command-based is a "declarative" paradigm, very little robot logic should
 * actually be handled in the {@link Robot} periodic methods (other than the
 * scheduler calls). Instead, the structure of the robot (including subsystems,
 * commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems
  private final CANDriveSubsystem driveSubsystem = new CANDriveSubsystem();
  private final CANFuelSubsystem fuelSubsystem = new CANFuelSubsystem();

  // Flight Joystick controllers for driver and operator
  private final CommandJoystick driverJoystick = new CommandJoystick(DRIVER_CONTROLLER_PORT);
  private final CommandJoystick operatorJoystick = new CommandJoystick(OPERATOR_CONTROLLER_PORT);

  // The autonomous chooser
  private final SendableChooser<Command> autoChooser = new SendableChooser<>();

  /**
   * The container for the robot. Contains subsystems, OI devices, and commands.
   */
  public RobotContainer() {
    configureBindings();

    // Set the options to show up in the Dashboard for selecting auto modes
    autoChooser.setDefaultOption("Autonomous", Autos.exampleAuto(driveSubsystem, fuelSubsystem));
  }

  /**
   * Use this method to define your trigger->command mappings. Uses Flight
   * Joystick buttons for control.
   *
   * Driver Joystick (Port 0): Y-axis for forward/back, X-axis (twist) for rotation
   * Operator Joystick (Port 1): Button 3 = Intake, Button 1 (Trigger) = Launch, Button 2 = Eject
   */
  private void configureBindings() {

    // While button 3 on operator joystick is held, intake fuel
    operatorJoystick.button(INTAKE_BUTTON)
        .whileTrue(fuelSubsystem.runEnd(() -> fuelSubsystem.intake(), () -> fuelSubsystem.stop()));

    // While trigger (button 1) on operator joystick is held, spin up for 1 second
    // then launch fuel. When released, stop.
    operatorJoystick.button(LAUNCH_BUTTON)
        .whileTrue(fuelSubsystem.spinUpCommand().withTimeout(SPIN_UP_SECONDS)
            .andThen(fuelSubsystem.launchCommand())
            .finallyDo(() -> fuelSubsystem.stop()));

    // While button 2 on operator joystick is held, eject fuel back out the intake
    operatorJoystick.button(EJECT_BUTTON)
        .whileTrue(fuelSubsystem.runEnd(() -> fuelSubsystem.eject(), () -> fuelSubsystem.stop()));

    // Set the default command for the drive subsystem using the driver's flight
    // joystick. Y-axis (forward/back on stick) controls speed, X-axis (twist/roll)
    // controls rotation. Both axes are inverted so pushing stick forward = drive
    // forward and twisting right = turn right. Scaled for controllability.
    driveSubsystem.setDefaultCommand(
        driveSubsystem.driveArcade(
            () -> -driverJoystick.getY() * DRIVE_SCALING,
            () -> -driverJoystick.getTwist() * ROTATION_SCALING));
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    return autoChooser.getSelected();
  }
}
