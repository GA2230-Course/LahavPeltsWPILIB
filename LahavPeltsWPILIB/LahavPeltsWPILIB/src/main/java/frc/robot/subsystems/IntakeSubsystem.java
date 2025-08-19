package frc.robot.subsystems;

public class IntakeSubsystem {
    
    private boolean isOpen = false;

    public IntakeSubsystem() {}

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
