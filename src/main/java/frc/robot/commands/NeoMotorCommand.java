package frc.robot.commands;

import java.net.NetworkInterface;

import com.revrobotics.spark.SparkMax;

import edu.wpi.first.networktables.DoubleSubscriber;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableEntry;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.NeoMotorSubsystem;

public class NeoMotorCommand extends Command {

    private final NeoMotorSubsystem subsystem;
    //private double motorMultiplier = 8;
    // private final double percentTriggerHeldDown;
    //private CommandXboxController joystick;

    private DoubleSubscriber dSubscriber = NetworkTableInstance.getDefault().getDoubleTopic("Motor Multiplier").subscribe(0);

    public NeoMotorCommand(NeoMotorSubsystem neoMotorSubsystem) {
        subsystem = neoMotorSubsystem;

        //NetworkTableInstance.getDefault().getDoubleTopic("Motor Multiplier").publish().set(0);
    }

    @Override
    public void initialize() {
        System.out.println("Initializing");
        subsystem.pull();
        //motorMultiplier = dSubscriber.getAsDouble();
    }

    @Override
    public void execute() {
        /*System.out.println("Running");
        double rightTriggerAxis = joystick.getRightTriggerAxis();
        double leftTriggerAxis = -joystick.getLeftTriggerAxis();

        double combinedRotationVelocity = rightTriggerAxis + leftTriggerAxis;

        motor.setVoltage(motorMultiplier * (combinedRotationVelocity));*/
    }

    @Override
    public void end(boolean interrupted) {
        System.out.println("Ending");
        subsystem.stop();
    }
}
