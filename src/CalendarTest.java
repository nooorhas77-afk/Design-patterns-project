public class CalendarTest {

    public static void main(String[] args) {

        CalendarService calendar1 =
            new CalendarAdapter(new ExternalCalendar());

        CalendarService calendar2 =
            new LegacyCalendarAdapter(new LegacyCalendar());

        System.out.println("--- External Calendar ---");
        testCalendar(calendar1);

        System.out.println("\n--- Legacy Calendar ---");
        testCalendar(calendar2);
    }

    public static void testCalendar(CalendarService calendar) {

        calendar.addAppointment(
            "Civil Engineering",
            "2026-12-10",
            "10:00"
        );

        calendar.removeAppointment(
            "Civil Engineering",
            "2026-12-10",
            "10:00"
        );
    }
}