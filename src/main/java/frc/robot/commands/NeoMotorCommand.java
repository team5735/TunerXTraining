package frc.robot.commands;

import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj2.command.Command;

public class NeoMotorCommand extends Command {

    private final SparkMax motor;

    public NeoMotorCommand(SparkMax motor) {
        this.motor = motor;
    }

    @Override
    public void initialize() {
        System.out.println("Initializing");
        motor.setVoltage(1);
    }

    @Override
    public void execute() {
        System.out.println("Running");
    }

    @Override
    public void end(boolean interrupted) {
        System.out.println("Ending");
        motor.setVoltage(0);
    }
}
