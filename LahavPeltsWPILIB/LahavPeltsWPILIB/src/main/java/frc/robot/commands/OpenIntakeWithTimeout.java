package frc.robot.commands;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.IntakeSubsystem;

public class OpenIntakeWithTimeout extends Command {
    private final IntakeSubsystem intake;
    private final double duration;
    private double startTime;

    public OpenIntakeWithTimeout(IntakeSubsystem intake, double duration) {
        this.intake = intake;
        this.duration = duration;
        addRequirements(intake); 
    }

    @Override
    public void initialize() {
        startTime = Timer.getFPGATimestamp();
        intake.open();
    }

    @Override
    public void end(boolean interrupted) {
        intake.close();
    }

    @Override
    public boolean isFinished() {
        return (Timer.getFPGATimestamp() - startTime) >= duration;
    }
}
