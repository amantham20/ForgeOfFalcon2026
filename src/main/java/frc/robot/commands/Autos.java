// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.subsystems.CANFuelSubsystem;
import frc.robot.subsystems.CANDriveSubsystem;

public final class Autos {
  // Example autonomous command which drives forward, then launches fuel.
  public static final Command exampleAuto(CANDriveSubsystem driveSubsystem, CANFuelSubsystem fuelSubsystem) {
    return new SequentialCommandGroup(
        // Drive forward at 50% for 0.25 seconds
        driveSubsystem.driveArcade(() -> 0.5, () -> 0).withTimeout(.25),
        // Stop driving
        driveSubsystem.driveArcade(() -> 0, () -> 0),
        // Spin up the launcher for 1 second
        fuelSubsystem.spinUpCommand().withTimeout(1),
        // Launch fuel for 9 seconds
        fuelSubsystem.launchCommand().withTimeout(9),
        // Stop all fuel rollers
        fuelSubsystem.runOnce(() -> fuelSubsystem.stop()));
  }
}
