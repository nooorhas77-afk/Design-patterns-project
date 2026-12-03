import java.util.ArrayList;
import java.util.List;

public class LegacyCalendar {

    private final List<String> appointments = new ArrayList<>();

    public void insertBooking(String bookingDetails) {

        appointments.add(bookingDetails);

        System.out.println("Legacy booking added: " + bookingDetails);
    }

    public void cancelBooking(String bookingDetails) {

        if (appointments.remove(bookingDetails)) {
            System.out.println("Legacy booking cancelled: " + bookingDetails);
        } else {
            System.out.println("Booking not found.");
        }
    }
}