package frc.robot;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.commands.NeoMotorCommand;

public class RobotContainer {

    private final static int neoMotorID = 26;

    private final CommandXboxController joystick = new CommandXboxController(0);

    private final SparkMax neoMotor = new SparkMax(neoMotorID, MotorType.kBrushless);

    private final NeoMotorCommand neoMotorCommand = new NeoMotorCommand(neoMotor, joystick);

    // public final CommandSwerveDrivetrain drivetrain = TunerConstants.createDrivetrain();

    public RobotContainer() {
        configureBindings();
    }

    private void configureBindings() {
        joystick.x().whileTrue(neoMotorCommand);
    }
}
