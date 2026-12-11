// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.Elevator;

import edu.wpi.first.math.system.plant.DCMotor;

/** Add your docs here. */
public class ElevatorConstants {
    public static double kP = 50.0;
    public static double kI = 2.09;
    public static double kD = 1.0;
    public static double kG = 0.5;
    public static double kS = 0.0;
    public static double kV = 0.0;
    public static double kA = 0.0;
    public static double momentOfInertia = 4.0;   // carriage mass kg
    public static double gearing = 10.0;           // gear ratio
    public static double drumRadius = 0.0254;      // 1 inch in meters
    public static DCMotor gearbox = DCMotor.getNEO(2);
    public static double maxAcceleration = 2.0;    // m/s^2
    public static double minVoltage = -12.0;
    public static double maxVoltage = 12.0;
    public static double maxVelocity = 1.0;        // m/s

    public static int elevatorLeftMotorID = 11;
    public static int elevatorRightMotorID = 12;
    public static double positionConversionFactor = 1.0;
}
