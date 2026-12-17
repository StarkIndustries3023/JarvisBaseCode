package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants.ShooterConstants;
import frc.robot.subsystems.Shooter;


public class Shoot extends Command {
    Shooter shooter;
    CommandXboxController controller;

    public Shoot(Shooter shooter, CommandXboxController controller) {

        addRequirements(shooter);

        this.shooter = shooter;
        this.controller = controller;

    }

    @Override
    public void initialize() {}

    @Override
    public void execute() {

        shooter.setMotorRpm(controller.getRightTriggerAxis() * ShooterConstants.maxRPM);
        
    }


    @Override
    public void end(boolean interrupted) {}

    @Override
    public boolean isFinished() {

        return false;

    }

}
