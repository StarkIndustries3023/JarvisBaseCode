package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Indexer extends SubsystemBase {

    SparkMax indexerMotor = new SparkMax(11,MotorType.kBrushless);
    SparkMaxConfig indexerConfig;

    public Indexer() {

        indexerConfig = new SparkMaxConfig();
        indexerConfig
        .inverted(true)
        .idleMode(IdleMode.kBrake)
        .smartCurrentLimit(38)
        .voltageCompensation(12);
    }

@Override
public void periodic() {

}

public void setSpeed(double speed) {

    indexerMotor.set(speed);
}

}
