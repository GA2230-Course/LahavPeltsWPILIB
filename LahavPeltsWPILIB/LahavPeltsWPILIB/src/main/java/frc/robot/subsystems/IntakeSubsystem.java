package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeSubsystem extends SubsystemBase {
    
    private boolean isOpen = false;

    public IntakeSubsystem() {}

    @Override
    public void periodic() {
        System.out.println("Intake: " + (isOpen ? "opened" : "closed"));
    }

    public void open() {
        isOpen = true;
        System.out.println("Intake opened");
    }

    public void close() {
        isOpen = false;
        System.out.println("Intake closed");
    }

    public boolean isOpen() {
        return isOpen;
    }    
}
