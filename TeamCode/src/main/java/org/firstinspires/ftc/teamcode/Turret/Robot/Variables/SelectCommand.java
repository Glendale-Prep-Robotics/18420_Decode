package org.firstinspires.ftc.teamcode.Turret.Robot.Variables;

import java.util.Collections;
import java.util.Set;
import java.util.function.Supplier;

import dev.nextftc.core.commands.Command;
import dev.nextftc.core.commands.utility.NullCommand;

/**
 * A command that runs the specified command every time it is scheduled. Note that this command does not
 * inherit the requirements of the specified command. Any requirements should be passed to the constructor.
 */
public class SelectCommand extends Command {

    private final Supplier<Command> command;
    private Command selected = new NullCommand();

    public SelectCommand(Supplier<Command> command) {
        this(command, Collections.emptySet());
    }

    public SelectCommand(Supplier<Command> command, Set<Object> requirements) {
        this.command = command;
        this.setRequirements(requirements);
    }

    public SelectCommand(Supplier<Command> command, Object... requirements) {
        this.command = command;
        this.setRequirements(requirements);
    }

    @Override
    public void start() {
        selected = command.get();
        selected.start();
        this.setInterruptible(selected.getInterruptible());
    }

    @Override
    public void update() {
        selected.update();
    }

    @Override
    public void stop(boolean interrupted) {
        selected.stop(interrupted);
    }

    @Override
    public boolean isDone() {
        return selected.isDone();
    }
}