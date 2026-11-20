package frc.robot.subsystems;

import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.controls.VelocityVoltage;

import edu.wpi.first.networktables.DoublePublisher;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import frc.robot.Constants.ShooterConstants;


public class Shooter extends SubsystemBase {

    TalonFX leftMotor = new TalonFX(10);
    TalonFX rightMotor = new TalonFX(15);

    private final NetworkTable shooterTable = NetworkTableInstance.getDefault().getTable("Shooter");
    private final DoublePublisher shooterRPMPub = shooterTable.getDoubleTopic("Shooter RPM").publish();

public Shooter() {

    TalonFXConfiguration leftConfig = new TalonFXConfiguration();
    leftConfig.Slot0.kP = ShooterConstants.shooterP;
    leftConfig.Slot0.kV = ShooterConstants.shooterV;
    leftConfig.Slot0.kS = ShooterConstants.shooterS;

    leftConfig.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;

    leftMotor.getConfigurator().apply(leftConfig);

    TalonFXConfiguration rightConfig = new TalonFXConfiguration();
    rightConfig.Slot0.kP = ShooterConstants.shooterP;
    rightConfig.Slot0.kV = ShooterConstants.shooterV;
    rightConfig.Slot0.kS = ShooterConstants.shooterS;

    rightConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;

    rightMotor.getConfigurator().apply(rightConfig);

}

public double readMotorSpeed() {


    StatusSignal<AngularVelocity> velocitySignal = leftMotor.getVelocity();
    double rotationsPerSecond = velocitySignal.getValueAsDouble();
    double rpm = rotationsPerSecond * 60.0;
    return rpm;

}

@Override
public void periodic() {

    shooterRPMPub.set(readMotorSpeed());

}

public void setMotorRpm(double rpm){

    leftMotor.setControl(new VelocityVoltage(rpm/60));
    rightMotor.setControl(new VelocityVoltage(rpm/60));

}

public void stop() {

    leftMotor.set(0);
    rightMotor.set(0);

}

}
