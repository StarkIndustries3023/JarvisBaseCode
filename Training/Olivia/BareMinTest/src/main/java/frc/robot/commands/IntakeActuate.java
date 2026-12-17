package frc.robot.commands;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.IntakeActuator;
import frc.robot.subsystems.Intaker;
import frc.robot.Constants;

public class IntakeActuate extends Command {

    IntakeActuator intakeActuator;
    Intaker intaker;
    CommandXboxController controller;
    boolean intakeActuatorAtSetPoint = false;

    public IntakeActuate(IntakeActuator intakeActuator, Intaker intaker) {

        addRequirements(intakeActuator,intaker);

        this.intakeActuator = intakeActuator;
        this.intaker = intaker;

    }

 @Override
 public void execute() {

    intakeActuator.homeIntakeActuator();
    if(intakeExtended){

 }

 }

@Override
public void execute() {

    if(intakeActuator.getIntakeActuatorHomedState()){
        if(intakeExtended){
            intaker.serSpeed(-.2);
            System.out.printIn("Intake Speed -0.2");
            intakeActuator.moveIntake(Rotation2d.fromRotations(Constants.IntakeActuatorConstants.retractedAngle));


        }
    }


}








 }








}
