package frc.robot;


import static edu.wpi.first.units.Units.Radians;
import static edu.wpi.first.units.Units.RotationsPerSecond;

import java.io.Console;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.math.controller.ArmFeedforward;
import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.generated.Contants;

public class IntakeSubsystem extends SubsystemBase{
    private static final double GEAR_REDUCTION = 61.25;
    private final TalonFX intakeslapedown = new TalonFX(Contants.intake_Slapdown_ID);
    private final TalonFX intakeroller = new TalonFX(Contants.intake_roller_ID);
    private final ArmFeedforward ff = new ArmFeedforward(Contants.KS, Contants.KG, Contants.KV);
    
        public IntakeSubsystem(){
            //slapdown
            TalonFXConfiguration slapdown = new TalonFXConfiguration();
            slapdown.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
            slapdown.MotorOutput.NeutralMode = NeutralModeValue.Coast;
            slapdown.Feedback.SensorToMechanismRatio = IntakeSubsystem.GEAR_REDUCTION;
            intakeslapedown.getConfigurator().apply(slapdown);
            
            intakeslapedown.setPosition(Contants.START_POS);
            
            //roller
            TalonFXConfiguration roller = new TalonFXConfiguration();
            roller.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
            roller.CurrentLimits.StatorCurrentLimit = 5;
            intakeroller.getConfigurator().apply(roller);
    }

    public void fowardRoll(){
        intakeroller.setVoltage(
            Contants.ROLL_IN_VOLTS
        );
    }
    public void reverseRoll(){
        intakeroller.setVoltage(
            Contants.ROLL_OUT_VOLTS 
        );
    }
    public void stopRoll(){
        intakeroller.setVoltage(0);
    }
    public void runslapdown(AngularVelocity velocity){
        intakeslapedown.setVoltage(ff.calculate(getslapdownpos().in(Radians), velocity.in(RotationsPerSecond)));
    }
    public Angle getslapdownpos(){
        return intakeslapedown.getPosition().getValue();
    }
     public Command getLiftCommand() {
        return runEnd(() -> runslapdown(Contants.LIFT_VEL), () -> intakeslapedown.setVoltage(0))
                .until(() -> getslapdownpos().gte(Contants.UPPER_RELEASE_POS));
    }
    public Command getstopRollCommand(){
        return Commands.runOnce(()-> stopRoll());
    }
    public Command getSlapDownCommand(){
        return runEnd(()-> runslapdown(Contants.SLAPDOWN_VEL) , ()-> intakeslapedown.setVoltage(0))
                .until(()-> getslapdownpos().lte(Contants.LOWER_RELEASE_POS));
    }
    public Command zeroslapDownPos(){
        return Commands.runOnce(() -> intakeslapedown.setPosition(Contants.LIMIT_POS)).ignoringDisable(true);
    }

}

