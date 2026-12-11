// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.Elevator;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Elevator extends SubsystemBase {
  /** Creates a new Elevator. */
  public ElevatorIO io;
  ElevatorInputsAutoLogged inputs = new ElevatorInputsAutoLogged();


  public Elevator(ElevatorIO io) {
    this.io = io;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    io.updateInputs(inputs);
    Logger.processInputs("Elevator", inputs);
  }

   public Command setVoltageCommand(double voltage) {
        return Commands.runOnce(() -> io.setVoltage(voltage), this);
    }

    public Command setPosition(double height) {
        return Commands.runOnce(() -> io.setPosition(height), this);
    }

    public Command stopCommand() {
        return Commands.runOnce(() -> io.stop(), this);
    }
}
