import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AppointmentLogObserver
        implements AppointmentObserver {

    private final List<String> logs = new ArrayList<>();

    @Override
    public void update(String action, Appointment appointment) {

        String entry = action + " | " + appointment;

        logs.add(entry);

        System.out.println("[Log] " + entry);
    }

    public List<String> getLogs() {

        return Collections.unmodifiableList(logs);
    }
}