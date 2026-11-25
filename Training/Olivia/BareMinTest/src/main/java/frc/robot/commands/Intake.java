package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Intaker;

public class Intake extends Command {
    Intaker intaker;
    CommandXboxController controller;
    boolean motorseton = false;

    public Intake(Intaker intaker) {
        addRequirements(intaker);

        this.intaker = intaker;

    }

    @Override
    public void execute() {
        if(motorseton) {
            intaker.setSpeed(0);
            System.out.println("speed 0");
            motorseton = false;
        } else {
            // would be negative usually but changed for the actuator
            intaker.setSpeed(0.67);
            System.out.println("speed -.67");
            motorseton = true;
        }
        System.out.println("Intaker triggered");
    }

    @Override
    public void end(boolean interrupted) {}
    
    @Override
    public boolean isFinished() {
        System.out.println("Intaker trigger finished");
        return true;
    }


}
