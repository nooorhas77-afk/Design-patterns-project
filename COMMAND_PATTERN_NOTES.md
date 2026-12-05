# Command Pattern Implementation

## Classes
- `Command`: common interface with `execute()` and `undo()`.
- `AddAppointmentCommand`: encapsulates appointment creation; Undo cancels the created appointment.
- `CancelAppointmentCommand`: encapsulates cancellation; Undo restores the original appointment with the same reference ID.
- `CommandInvoker`: executes commands and stores successful commands in a stack so the latest action can be undone.

## Integration
`Main` creates one `CommandInvoker`. Adding and cancelling appointments now go through command objects. Menu option **7. Undo Last Action** calls `undoLastCommand()`.

`AppointmentManager` retains its existing add/cancel operations and Observer notifications. Two supporting methods were added:
- `getAppointmentById()` to retrieve the appointment before cancellation.
- `restoreAppointment()` to restore a cancelled appointment through its original `CalendarService`, preserve its ID, and notify observers with `RESTORED`.

## SOLID relationship
- **SRP:** each command class represents one operation; `CommandInvoker` is responsible for execution history.
- **OCP:** new appointment operations can be added as new `Command` implementations without rewriting the invoker.
- **LSP:** both concrete commands can be used wherever the `Command` interface is expected.
- **DIP:** the invoker depends on the `Command` abstraction, not concrete command classes.

## Demo
1. Choose option 2 and add an appointment.
2. Choose option 7. The appointment is removed from the manager and calendar.
3. Add another appointment, then cancel it using option 3.
4. Choose option 7. The cancelled appointment is restored with its original ID.

The UML file `مشروع انماط التصميم_.drawio` includes the added Command classes and relationships.
