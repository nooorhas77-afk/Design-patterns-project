import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class AppointmentManager implements AppointmentSubject {

    private final List<AppointmentObserver> observers =
            new ArrayList<>();

    private final List<Appointment> appointments =
            new ArrayList<>();

    private int nextId = 1;

    @Override
    public void attach(AppointmentObserver observer) {

        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void detach(AppointmentObserver observer) {

        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String action,
                                Appointment appointment) {

        for (AppointmentObserver observer : observers) {

            observer.update(action, appointment);
        }
    }

    public Appointment addAppointment(
            String type,
            String date,
            String time,
            CalendarService calendarService) {

        calendarService.addAppointment(type, date, time);

        Appointment appointment = new Appointment(
                nextId++,
                type,
                date,
                time,
                calendarService
        );

        appointments.add(appointment);

        notifyObservers("ADDED", appointment);

        return appointment;
    }

    public boolean cancelAppointment(int appointmentId) {

        Iterator<Appointment> iterator =
                appointments.iterator();

        while (iterator.hasNext()) {

            Appointment appointment = iterator.next();

            if (appointment.getId() == appointmentId) {

                appointment.getCalendarService()
                        .removeAppointment(
                                appointment.getConsultationType(),
                                appointment.getDate(),
                                appointment.getTime()
                        );

                iterator.remove();

                notifyObservers("CANCELLED", appointment);

                return true;
            }
        }

        return false;
    }


    // Find an appointment by its reference ID.
    public Appointment getAppointmentById(int appointmentId) {
        for (Appointment appointment : appointments) {
            if (appointment.getId() == appointmentId) {
                return appointment;
            }
        }
        return null;
    }

    // Restore the original appointment during an Undo operation.
    // The same Appointment object and ID are preserved.
    public boolean restoreAppointment(Appointment appointment) {
        if (appointment == null || getAppointmentById(appointment.getId()) != null) {
            return false;
        }

        appointment.getCalendarService().addAppointment(
                appointment.getConsultationType(),
                appointment.getDate(),
                appointment.getTime()
        );

        appointments.add(appointment);
        notifyObservers("RESTORED", appointment);
        return true;
    }

    public List<Appointment> getAppointments() {

        return Collections.unmodifiableList(appointments);
    }
}
