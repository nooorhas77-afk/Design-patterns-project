/**
 * Encapsulates the operation of adding an appointment.
 */
public class AddAppointmentCommand implements Command {

    private final AppointmentManager manager;
    private final String consultationType;
    private final String date;
    private final String time;
    private final CalendarService calendarService;
    private Appointment createdAppointment;

    public AddAppointmentCommand(
            AppointmentManager manager,
            String consultationType,
            String date,
            String time,
            CalendarService calendarService) {
        this.manager = manager;
        this.consultationType = consultationType;
        this.date = date;
        this.time = time;
        this.calendarService = calendarService;
    }

    @Override
    public boolean execute() {
        createdAppointment = manager.addAppointment(
                consultationType, date, time, calendarService);
        return createdAppointment != null;
    }

    @Override
    public void undo() {
        if (createdAppointment != null) {
            manager.cancelAppointment(createdAppointment.getId());
        }
    }

    public Appointment getCreatedAppointment() {
        return createdAppointment;
    }
}
