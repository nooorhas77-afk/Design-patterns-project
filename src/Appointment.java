public class Appointment {

    private final int id;
    private final String consultationType;
    private final String date;
    private final String time;
    private final CalendarService calendarService;

    public Appointment(int id, String consultationType,
                       String date, String time,
                       CalendarService calendarService) {

        this.id = id;
        this.consultationType = consultationType;
        this.date = date;
        this.time = time;
        this.calendarService = calendarService;
    }

    public int getId() {
        return id;
    }

    public String getConsultationType() {
        return consultationType;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public CalendarService getCalendarService() {
        return calendarService;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | " + consultationType
                + " | " + date + " | " + time;
    }
}