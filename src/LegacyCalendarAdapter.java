public class LegacyCalendarAdapter implements CalendarService {

    private final LegacyCalendar legacyCalendar;

    public LegacyCalendarAdapter(LegacyCalendar legacyCalendar) {
        this.legacyCalendar = legacyCalendar;
    }

    @Override
    public void addAppointment(String type, String date, String time) {

        String bookingDetails = type + " - " + date + " - " + time;

        legacyCalendar.insertBooking(bookingDetails);
    }

    @Override
    public void removeAppointment(String type, String date, String time) {

        String bookingDetails = type + " - " + date + " - " + time;

        legacyCalendar.cancelBooking(bookingDetails);
    }
}