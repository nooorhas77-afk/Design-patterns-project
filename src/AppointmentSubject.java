 public interface AppointmentSubject {

    void attach(AppointmentObserver observer);

    void detach(AppointmentObserver observer);

    void notifyObservers(String action,
                         Appointment appointment);

} 