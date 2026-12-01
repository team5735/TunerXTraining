package frc.robot.Commands;

import com.ctre.phoenix6.swerve.SwerveRequest;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.CommandSwerveDrivetrain;

public class TurnLeftCommand extends Command{

    private SwerveRequest.FieldCentric drive;
    private CommandSwerveDrivetrain drivetrain;

    public TurnLeftCommand(SwerveRequest.FieldCentric drive, CommandSwerveDrivetrain drivetrain) {
        this.drive = drive;
        this.drivetrain = drivetrain;
    }

    @Override
    public void initialize() {
        
    }

    @Override
    public void execute() {
        
    }

    @Override
    public void end(boolean interrupted) {
        
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
