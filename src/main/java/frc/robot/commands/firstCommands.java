package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;

public class firstCommands extends Command{
    
public firstCommands(){


}

@Override
public void initialize() {
    //Very first time only it runs
    System.out.println("Starting Frame");
}

@Override
public void execute() {
    //runs while the command is running
    // System.out.println("a Running frame");

}

@Override
public void end(boolean interrupted) {
    //runs only the frame the ends it off
    // System.out.println("Ending Frame");
}

@Override
public boolean isFinished() {
        //isFinished forces an end to run "end" automatically

    return false;
}

}
