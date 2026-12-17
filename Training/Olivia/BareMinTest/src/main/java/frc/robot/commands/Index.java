package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

import frc.robot.subsystems.Indexer;

public class Index extends Command {

    Indexer indexer;
    CommandXboxController controller;

public Index(Indexer indexer, CommandXboxController controller) {

    addRequirements(indexer);

    this.indexer = indexer;
    this.controller = controller;

}

@Override
public void initialize() {}

@Override
public void execute() {

    indexer.setSpeed(controller.getLeftTriggerAxis() * 0.1);

}

@Override
public void end(boolean interrupted) {}

@Override
public boolean isFinished() {
    
    return false;
    
}

}
