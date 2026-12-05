/**
 * Command interface for appointment operations.
 */
public interface Command {
    boolean execute();
    void undo();
}
