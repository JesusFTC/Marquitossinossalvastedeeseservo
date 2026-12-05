package org.firstinspires.ftc.teamcode.Chasis;


import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

public class ChasisCommand extends CommandBase {
    private final ChasisSusbystem chasisSusbystem;
    private GamepadEx controller;

    public ChasisCommand(ChasisSusbystem subsystem, GamepadEx controller){
        this.chasisSusbystem = subsystem;
        this.controller = controller;
        addRequirements(chasisSusbystem);
    }

    @Override
    public void initialize() {
    }

    @Override
    public void execute() {
        chasisSusbystem.motorConversions(controller.getLeftX(),
                                            controller.getLeftY(),
                                                controller.getRightX());
    }

    public void slow() {
        if(controller.getButton(GamepadKeys.Button.RIGHT_STICK_BUTTON)){
        chasisSusbystem.motorConversions(controller.getLeftX() / 2,
                controller.getLeftY() / 2,
                controller.getRightX() / 2);
        }
    }
    @Override
    public void end(boolean interrupted) {
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
