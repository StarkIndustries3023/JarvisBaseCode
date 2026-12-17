package frc.robot.subsystems;

import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intaker extends SubsystemBase {

    // need to change the deviceId to the indexers since we are professional motor smokers... intakes usual deviceId would be 13
    // fixed now DO NOT TOUCH X it's evil evil evil!!!!
    SparkMax intakerMotor = new SparkMax(13, MotorType.kBrushless);
    SparkMaxConfig intakerConfig;

    public boolean intakeActuatorAngleSafe = true;

    public Intaker() {

        intakerConfig = new SparkMaxConfig();
        intakerConfig
        .inverted(true)
        .idleMode(IdleMode.kBrake)
        .smartCurrentLimit(38)
        .voltageCompensation(12);
    }

    @Override
    public void periodic() {

    }

    public void setSpeed(double speed) {

        if(intakeActuatorAngleSafe) {
        intakerMotor.set(speed);
        } else {
            intakerMotor.set(0);
            System.out.println("Intake failed to reach safe angle");
        }
    }

}
