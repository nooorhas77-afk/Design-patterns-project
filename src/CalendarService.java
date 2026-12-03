public interface CalendarService {

    void addAppointment(String type, String date, String time);

    void removeAppointment(String type, String date, String time);

}