// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import frc.robot.subsystems.IntakeSubsystem;

public class Robot extends TimedRobot {
    private IntakeSubsystem intake;

    @Override
    public void robotInit() {
        intake = new IntakeSubsystem();
    }

    @Override
    public void autonomousInit() {
        intake.open();   // Autonomous - OPEN
    }

    @Override 
    public void teleopInit() {
        intake.close();  // Teleop - CLOSE
    }

    @Override
    public void robotPeriodic() {
        intake.periodic();
    }
}
