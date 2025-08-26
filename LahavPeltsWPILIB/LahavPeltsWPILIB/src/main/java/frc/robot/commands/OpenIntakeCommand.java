package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.IntakeSubsystem;

public class OpenIntakeCommand extends Command {
  private final IntakeSubsystem intake;

  public OpenIntakeCommand(IntakeSubsystem subsystem) {
    this.intake = subsystem;
    addRequirements(subsystem);
  }

  @Override
  public void initialize() {
    intake.open();
  }

  @Override
  public boolean isFinished() {
    return true;
  }
}
