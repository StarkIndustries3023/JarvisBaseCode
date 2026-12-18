package frc.robot.subsystems;

import com.ctre.phoenix6.sim.TalonFXSimState.MotorType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.config.SparkFlexConfig;

import edu.wpi.first.networktables.BooleanPublisher;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeActuator extends SubsystemBase {

    SparkFlex intakeActuator = new SparkFlex(12, MotorType.kBrushless);
    SparkFlexConfig intakeActuatorConfig;
    SparkClosedLoopController intakeActuatorController;

    private NetworkTableInstance inst;
    private NetworkTable intakeTable = NetworkTableInstance.getDefault().getTable("Intake Actuator");
    private BooleanPublisher extendedLimitPub = intakeTable.getBooleanTopic("Extended Limit").publish();
    private BooleanPublisher retractedLimitPub = intakeTable.getBooleanTopic("Retracted Limit").publish();


}
