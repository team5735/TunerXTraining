// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.commands.firstCommands;

public class RobotContainer {
    private final CommandXboxController joystick = new CommandXboxController(0);

   

    private final firstCommands neoMotorCommands = new firstCommands();

    public RobotContainer() {
        configureBindings();        
    }

    private void configureBindings() {
        // Note that X is defined as forward according to WPILib convention,
        // and Y is defined as to the left according to WPILib convention.

        joystick.x().whileTrue(neoMotorCommands);

     

    }

   
}
