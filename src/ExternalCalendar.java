import java.util.ArrayList;
import java.util.List;

public class ExternalCalendar {

    private final List<String> events = new ArrayList<>();

    public void createEvent(String title, String dateTime) {

        String event = title + " | " + dateTime;
        events.add(event);

        System.out.println("Calendar event created: " + event);
    }

    public void deleteEvent(String title, String dateTime) {

        String event = title + " | " + dateTime;

        if (events.remove(event)) {
            System.out.println("Calendar event deleted: " + event);
        } else {
            System.out.println("Event not found.");
        }
    }
}