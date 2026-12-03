package frc.robot.commands;

import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

public class NeoMotorCommand extends Command {

    private final SparkMax motor;
    private final int motorMultiplier = 4;
    // private final double percentTriggerHeldDown;
    private CommandXboxController joystick;

    public NeoMotorCommand(SparkMax motor, CommandXboxController joystick) {
        this.motor = motor;
        this.joystick = joystick;
    }

    @Override
    public void initialize() {
        System.out.println("Initializing");
    }

    @Override
    public void execute() {
        System.out.println("Running");
        double rightTriggerAxis = joystick.getRightTriggerAxis();
        double leftTriggerAxis = -joystick.getLeftTriggerAxis();
        motor.setVoltage(motorMultiplier * (rightTriggerAxis + leftTriggerAxis));
    }

    @Override
    public void end(boolean interrupted) {
        System.out.println("Ending");
        motor.setVoltage(0);
    }
}
