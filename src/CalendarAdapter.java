public class CalendarAdapter implements CalendarService {

    private final ExternalCalendar externalCalendar;

    public CalendarAdapter(ExternalCalendar externalCalendar) {
        this.externalCalendar = externalCalendar;
    }

    @Override
    public void addAppointment(String type, String date, String time) {

        String dateTime = date + "T" + time;

        externalCalendar.createEvent(type, dateTime);
    }

    @Override
    public void removeAppointment(String type, String date, String time) {

        String dateTime = date + "T" + time;

        externalCalendar.deleteEvent(type, dateTime);
    }
}