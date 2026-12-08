package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import java.net.NetworkInterface;

import com.revrobotics.spark.SparkMax;

import edu.wpi.first.networktables.DoubleSubscriber;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableEntry;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

public class NeoMotorSubsystem extends SubsystemBase{

    private final SparkMax motor = new SparkMax(26, MotorType.kBrushless); 

    private double motorMultiplier = 8;
    //private CommandXboxController joystick;
    //private DoubleSubscriber dSubscriber = NetworkTableInstance.getDefault().getDoubleTopic("Motor Multiplier").subscribe(0);

    public NeoMotorSubsystem() {
        motor.setInverted(true);
        NetworkTableInstance.getDefault().getDoubleTopic("Motor Multiplier").publish().set(0);
    }

    public void push() {
        motor.setVoltage(-1);
    }

    public void pull() {
        motor.setVoltage(1);

    }

    public void stop() {
        motor.setVoltage(0);

    }
}
 