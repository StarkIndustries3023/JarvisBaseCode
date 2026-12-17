// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

/* CAN ID's
0 roborio
1 rev pdp
2 front left krakenx60 drive
3 front right krakenx60 drive
4 back left krakenx60 drive
5 back right krakenx60 drive
6 front left sparkmax neo550 angle
7 front right sparkmax neo550 angle
8 back left sparkmax neo550 angle
9 back right sparkmax neo550 angle
10 left motor on shooter
11 Indexer motor neo 550 using spark max
12 intake actuator 
13 Intake motor neo 550 using spark max
15 right motor on shooter
21 swervedrive pigeon2

 */

package frc.robot;
import edu.wpi.first.math.util.Units;
import frc.robot.util.Gains;

public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
    public static final double DEADBAND = 0.05;
  }

  public final class ShooterConstants {
    public static final double shooterP = 0.1;
    public static final double shooterV = 0.1;
    public static final double shooterS = 0.1;

    public static final double maxRPM = 3000;
  }

  public final class IndexerConstants {
    public static final double speed = 0.1;
  }

  public final class IntakeAcutatorConstants {
    public static final double retractedAngle = 0.03;
    public static final double extendedAngle = 0.54;
  }

  public static final double MAX_SPEED = Units.feetToMeters(4);

  public static final double HOMING_SPEED = 0.15;
  

  
  public static class CAN_ID {
    public static final int INTAKE_ACTUATOR_ID = 11;
    public static final int IMU_ID = 20;
  }

  public static class GAINS {
    public static Gains INTAKE_ACTUATOR = new Gains(20, 0, 0, 0, 12);
  }

  public static final Double[] MODULE_OFFSETS = {315.0, 225.0, 45.0, 135.0};

}
