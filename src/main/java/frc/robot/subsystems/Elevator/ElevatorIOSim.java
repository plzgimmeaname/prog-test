// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.Elevator;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.trajectory.TrapezoidProfile;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.simulation.ElevatorSim;
import frc.robot.util.LoggedTunableNumber;

public class ElevatorIOSim implements ElevatorIO {

    private static final LoggedTunableNumber kP = new LoggedTunableNumber("Elevator/PID/kP", ElevatorConstants.kP);
    private static final LoggedTunableNumber kI = new LoggedTunableNumber("Elevator/PID/kI", ElevatorConstants.kI);
    private static final LoggedTunableNumber kD = new LoggedTunableNumber("Elevator/PID/kD", ElevatorConstants.kD);

    private double appliedVolts = 0.0;
    private double directVolts = 0.0;
    private double setpoint = 0.0;
    private boolean isVoltageMode = false;


    private final ElevatorSim sim;
    private final ProfiledPIDController pidController;

    public ElevatorIOSim() {
        sim = new ElevatorSim(LinearSystemId.createElevatorSystem(DCMotor.getNEO(2), ElevatorConstants.momentOfInertia, ElevatorConstants.drumRadius, ElevatorConstants.gearing), ElevatorConstants.gearbox, 0.0, 1.2, true, 0.0);
        pidController = new ProfiledPIDController(ElevatorConstants.kP, ElevatorConstants.kI, ElevatorConstants.kD, new TrapezoidProfile.Constraints(ElevatorConstants.maxVelocity, ElevatorConstants.maxAcceleration));
    }

    public void updateInputs(ElevatorInputs inputs) {
        sim.update(0.02);

        inputs.position = sim.getPositionMeters();
        inputs.velocity = sim.getVelocityMetersPerSecond() / ElevatorConstants.drumRadius;

        inputs.setpoint = this.setpoint;

        inputs.leftVoltage = appliedVolts;
        inputs.rightVoltage = appliedVolts;

        inputs.leftSupplyCurrent = sim.getCurrentDrawAmps();
        inputs.rightSupplyCurrent = sim.getCurrentDrawAmps();

        inputs.isVoltageMode = this.isVoltageMode;
        inputs.connected = true;

        LoggedTunableNumber.ifChanged(hashCode(), (vals) -> pidController.setPID(vals[0], vals[1], vals[2]), kP, kI, kD);

        if (isVoltageMode) {
            appliedVolts = MathUtil.clamp(directVolts, ElevatorConstants.minVoltage, ElevatorConstants.maxVoltage);
        } else {
            appliedVolts = MathUtil.clamp(pidController.calculate(inputs.position, setpoint) + ElevatorConstants.kG, ElevatorConstants.minVoltage, ElevatorConstants.maxVoltage);
        }

        sim.setInputVoltage(appliedVolts);
    }

    @Override
    public void setVoltage(double voltage) {
        isVoltageMode = true;
        this.directVolts = voltage;
    }

    @Override
    public void setPosition(double height) {
        if (isVoltageMode) {
            pidController.reset(sim.getPositionMeters(), sim.getVelocityMetersPerSecond());
            isVoltageMode = false;
        }
        this.setpoint = height;
    }

    @Override
    public void stop() {
        isVoltageMode = true;
        this.directVolts = 0.0;
    }
}
