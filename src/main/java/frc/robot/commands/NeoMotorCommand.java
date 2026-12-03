package frc.robot.commands;

import java.net.NetworkInterface;

import com.revrobotics.spark.SparkMax;

import edu.wpi.first.networktables.DoubleSubscriber;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableEntry;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

public class NeoMotorCommand extends Command {

    private final SparkMax motor;
    private double motorMultiplier = 8;
    // private final double percentTriggerHeldDown;
    private CommandXboxController joystick;

    private DoubleSubscriber dSubscriber = NetworkTableInstance.getDefault().getDoubleTopic("Motor Multiplier").subscribe(0);

    public NeoMotorCommand(SparkMax motor, CommandXboxController joystick) {
        this.motor = motor;
        this.joystick = joystick;

        NetworkTableInstance.getDefault().getDoubleTopic("Motor Multiplier").publish().set(0);

    }

    @Override
    public void initialize() {
        System.out.println("Initializing");

        motorMultiplier = dSubscriber.getAsDouble();
    }

    @Override
    public void execute() {
        System.out.println("Running");
        double rightTriggerAxis = joystick.getRightTriggerAxis();
        double leftTriggerAxis = -joystick.getLeftTriggerAxis();

        double combinedRotationVelocity = rightTriggerAxis + leftTriggerAxis;

        motor.setVoltage(motorMultiplier * (combinedRotationVelocity));
    }

    @Override
    public void end(boolean interrupted) {
        System.out.println("Ending");
        motor.setVoltage(0);
    }
}
