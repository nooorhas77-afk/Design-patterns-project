public class UserNotificationObserver
        implements AppointmentObserver {

    @Override
    public void update(String action, Appointment appointment) {

        System.out.println(
                "[Notification] Appointment "
                + action + " successfully."
        );

        System.out.println(
                "[Notification] " + appointment
        );
    }
}