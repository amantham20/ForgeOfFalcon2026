// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.RobotBase;

/**
 * Do NOT add any static variables to this class, or any initialization at all. Unless you know what
 * you are doing, do not modify this file except to change the parameter class to the startRobot
 * call.
 */
public final class Main {
  private Main() {}

  /**
   * Main initialization function. Do not perform any initialization here.
   *
   * <p>If you change your main robot class, change the parameter type.
   */
  public static void main(String... args) {
    RobotBase.startRobot(Robot::new);
  }
}


// package frc.robot;

// import edu.wpi.first.util.sendable.SendableRegistry;
// import edu.wpi.first.wpilibj.Joystick;
// import edu.wpi.first.wpilibj.TimedRobot;
// import edu.wpi.first.wpilibj.drive.DifferentialDrive;
// import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;

// /**
//  * This is a demo program showing the use of the DifferentialDrive class, specifically it contains
//  * the code necessary to operate a robot with tank drive and zero-turn functionality.
//  */
// public class Main extends TimedRobot {
//   // // Define motor controllers for all four motors
//   // private final PWMSparkMax m_leftMotor1 = new PWMSparkMax(1);
//   // private final PWMSparkMax m_leftMotor2 = new PWMSparkMax(2); // New motor for the left side
//   // private final PWMSparkMax m_rightMotor1 = new PWMSparkMax(4);
//   // private final PWMSparkMax m_rightMotor2 = new PWMSparkMax(3); // New motor for the right side

//   // // Launcher motor
//   // private final PWMSparkMax m_launcherMotor = new PWMSparkMax(5); 
//   // private final PWMSparkMax m_winchMotor = new PWMSparkMax(6);
//   // // Joystick
//   // private final Joystick m_joystick = new Joystick(0);  // Joystick on port 0

//   // // Button for the launcher
//   // private final int m_launcherButton = 1; // Button 1 on the joystick

//   // private final int m_winchForButton = 2;
//   // private final int m_winchBackButton = 3;
//   // // Differential drive system
//   // private DifferentialDrive m_robotDrive;
  
//   //   /** Called once at the beginning of the robot program. 
//   //      * @return */
//   //     public void Robot() {
//   //     m_robotDrive = new DifferentialDrive((leftSpeed) -> {
//   //     // Set both left motors
//   //     m_leftMotor1.set(leftSpeed);
//   //     m_leftMotor2.set(leftSpeed);
//   //   }, (rightSpeed) -> {
//   //     // Set both right motors
//   //     m_rightMotor1.set(rightSpeed);
//   //     m_rightMotor2.set(rightSpeed);
//   //   });
//   // }

//   // @Override
//   // public void teleopInit()
//   // {
//   //    // Set up the differential drive using both left and right motors
     

//   //   // Register motors for dashboard (optional)
//   //   SendableRegistry.addChild(m_robotDrive, m_leftMotor1);
//   //   SendableRegistry.addChild(m_robotDrive, m_leftMotor2);
//   //   SendableRegistry.addChild(m_robotDrive, m_rightMotor1);
//   //   SendableRegistry.addChild(m_robotDrive, m_rightMotor2);
//   //   SendableRegistry.addChild(m_robotDrive, m_launcherMotor);
//   // }
  
//   // @Override
//   // public void teleopPeriodic() {
//   //   // Get joystick inputs for arcade drive, flipped!
//   //   double speed = -m_joystick.getX();  // Use X-axis for forward/backward movement
//   //   double rotation = m_joystick.getY(); // Use Y-axis for rotation

//   //   // Apply deadband to joystick inputs
//   //   if (Math.abs(speed) < 0.1) {
//   //     speed = 0;
//   //   }
//   //   if (Math.abs(rotation) < 0.1) {
//   //     rotation = 0;
//   //   }

//   //   // Scale speed based on joystick input
//   //   //speed = speed * 0.5; // Example: Scale speed by 50%

//   //   // Drive the robot using arcade drive
//   //   m_robotDrive.arcadeDrive(speed, rotation);

//   //   // Check if the launcher button is pressed
//   //   if (m_joystick.getRawButton(m_launcherButton)) {
//   //     // Set the launcher motor to a specific speed (adjust as needed)
//   //     m_launcherMotor.set(0.4); // Example: 50% speed
//   //   } else {
//   //     // Stop the launcher motor
//   //     m_launcherMotor.set(0);
//   //   }

//   //   // Check if the winch button is pressed
//   //   if (m_joystick.getRawButton(m_winchForButton)) {
//   //     // Set the launcher motor to a specific speed (adjust as needed)
//   //     m_winchMotor.set(1); // Example: 50% speed
//   //   } else if (m_joystick.getRawButton(m_winchBackButton)) {
//   //     // Set the launcher motor to a specific speed (adjust as needed)
//   //     m_winchMotor.set(-0.4); // Example: 50% speed
//   //   } else {
//   //     // Stop the launcher motor
//   //     m_winchMotor.set(0);
//   //   }
//   // }
//   }
