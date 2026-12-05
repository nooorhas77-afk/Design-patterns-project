/**
 * Encapsulates the operation of cancelling an appointment.
 */
public class CancelAppointmentCommand implements Command {

    private final AppointmentManager manager;
    private final int appointmentId;
    private Appointment cancelledAppointment;

    public CancelAppointmentCommand(
            AppointmentManager manager, int appointmentId) {
        this.manager = manager;
        this.appointmentId = appointmentId;
    }

    @Override
    public boolean execute() {
        cancelledAppointment = manager.getAppointmentById(appointmentId);

        if (cancelledAppointment == null) {
            return false;
        }

        return manager.cancelAppointment(appointmentId);
    }

    @Override
    public void undo() {
        if (cancelledAppointment != null) {
            manager.restoreAppointment(cancelledAppointment);
        }
    }
}
