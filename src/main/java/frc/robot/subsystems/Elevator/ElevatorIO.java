// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.Elevator;

import static edu.wpi.first.units.Units.Amps;
import static edu.wpi.first.units.Units.Celsius;

import org.littletonrobotics.junction.AutoLog;
import edu.wpi.first.units.measure.Current;
import edu.wpi.first.units.measure.Temperature;


public interface ElevatorIO {
    @AutoLog
    public class ElevatorInputs {
        public double position = 0.0;
        public double setpoint = 0.0;
        public double velocity = 0.0;
        public double leftVoltage = 0.0;
        public double rightVoltage = 0.0;
        public Temperature leftTemperature = Celsius.of(0.0);
        public Temperature rightTemperature = Celsius.of(0.0);
        public double leftSupplyCurrent = 0.0;
        public double rightSupplyCurrent = 0.0;
        public Current leftStatorCurrent = Amps.of(0.0);
        public Current rightStatorCurrent = Amps.of(0.0);
        public boolean isVoltageMode = false;
        public boolean connected = false;
    }

    public default void updateInputs(ElevatorInputs inputs) {}

    public default void setVoltage(double voltage) {}

    public default void setPosition(double height) {}

    public default void stop() {}
}
