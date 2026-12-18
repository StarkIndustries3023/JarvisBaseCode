package frc.robot.subsystems;

import com.ctre.phoenix6.sim.TalonFXSimState.MotorType;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.networktables.BooleanPublisher;
import edu.wpi.first.networktables.DoublePublisher;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class IntakeActuator extends SubsystemBase {

    SparkFlex intakeActuator = new SparkFlex(12, MotorType.kBrushless);
    SparkFlexConfig intakeActuatorConfig;
    SparkClosedLoopController intakeActuatorController;

    private NetworkTableInstance inst;
    private NetworkTable intakeTable = NetworkTableInstance.getDefault().getTable("Intake Actuator");
    private BooleanPublisher extendedLimitPub = intakeTable.getBooleanTopic("Extended Limit").publish();
    private BooleanPublisher retractedLimitPub = intakeTable.getBooleanTopic("Retracted Limit").publish();
    private DoublePublisher intakeActuatorAnglePub = intakeTable.getDoubleTopic("Intake Actuator Angle").publish();
    private DoublePublisher intakeActuatorAbsoluteAnglePub = intakeTable.getDoubleTopic("Intake Actuator Absolute Angle").publish();
    private BooleanPublisher ifTriggeredOncePub = intakeTable.getBooleanTopic("Retract triggered once").publish();
    private BooleanPublisher intakeActuatorHomedPub = intakeTable.getBooleanTopic("Intake Actuator Homed").publish();
    
    private double allowedError = 0.02;

    private boolean intakeActuatorHomedState = false;

    boolean intakeActuatorAtExtendedAngle = false;
    boolean intakeActuatorAtRetractedAngle = false;

    private boolean currentIntakeState = false;

    private boolean ifTriggeredOnce = false;

    double actuatorEncoderOffset = 0;

    private double intakeActuatorAngle = 0;
    private double intakeActuatorAbsoluteAngle = 0;

    DigitalInput extendedLimitSwitch = new DigitalInput(6);
    private boolean extendedLimit = false;
    DigitalInput retractedLimitSwitch = new DigitalInput(5);
    private boolean retractedLimit = true;

    public IntakeActuator() {

        intakeActuatorController = intakeActuator.getClosedLoopController();

        intakeActuatorConfig = new SparkFlexConfig();
        intakeActuatorConfig
        .inverted(false)
        .idleMode(IdleMode.kBrake)
        .smartCurrentLimit(37)
        .voltageCompensation(12);

        intakeActuatorConfig.encoder
        .positionConversionFactor(1.0/(3 * 3 * 9))
        .velocityConversionFactor(1.0/(3 * 3 * 9));

        intakeActuatorConfig.closedLoop
        .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
        .positionWrappingEnabled(false)
        .outputRange(-Constants.GAINS.INTAKE_ACTUATOR.peakOutput, Constants.GAINS.INTAKE_ACTUATOR.peakOutput);
        intakeActuatorConfig.closedLoop.p(3.5).i(0.0).d(.001);
        intakeActuatorConfig.closedLoop.maxMotion
        .maxAcceleration(3)
        .cruiseVelocity(20);

        intakeActuator.configure(intakeActuatorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);



    }

    public boolean getExtendedLimitState() {

       return !extendedLimitSwitch.get();

    }

    public boolean getRetractedLimitState() {

        setIfTriggeredOnce();
        return !retractedLimitSwitch.get();

    }

    public boolean getIntakeState() {

        return currentIntakeState;;

    }

    public void setIfTriggeredOnce(){

        if(!retractedLimitSwitch.get())
        ifTriggeredOnce = true;
    }

    public boolean getIntakeActuatorHomedState() {

        return intakeActuatorHomedState;

    }

    public void setIntakeState(boolean newIntakeState) {

        currentIntakeState = newIntakeState;

    }

    public boolean getIntakeActuatorAtExtendedAngle() {

        if((Math.abs(intakeActuatorAngle - Constants.IntakeAcutatorConstants.retractedAngle)) <= allowedError) {
            intakeActuatorAtRetractedAngle = true;
           
        }
        else {

            intakeActuatorAtRetractedAngle = true;

        }

        return intakeActuatorAtRetractedAngle;

    }

    public void homeIntakeActuator() {

        if(!intakeActuatorHomedState) {

            if(getRetractedLimitState()) {

                intakeActuator.getEncoder().setPosition(0.0);
                System.out.println("Home Intake Actuator commanded");
                intakeActuatorHomedState = true;

            } else {

                System.out.println("Not Homed due to Retracted Limit Switch State false");
            }

        }

        else {

            System.out.println("Found in homed state");

        }

    }

    public void moveIntake(Rotation2d target) {


        
    }

}
