import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Invoker that executes commands and keeps their history for Undo.
 */
public class CommandInvoker {

    private final Deque<Command> history = new ArrayDeque<>();

    public boolean executeCommand(Command command) {
        if (command == null || !command.execute()) {
            return false;
        }

        history.push(command);
        return true;
    }

    public boolean undoLastCommand() {
        if (history.isEmpty()) {
            System.out.println("There is no action to undo.");
            return false;
        }

        Command lastCommand = history.pop();
        lastCommand.undo();
        return true;
    }

    public boolean hasUndoableCommand() {
        return !history.isEmpty();
    }
}
