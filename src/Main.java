
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.ServiceLoader;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Factory Method
        List<ConsultationFactory> factories =
                new ArrayList<>();

        ServiceLoader.load(ConsultationFactory.class)
                .forEach(factories::add);

        // Adapter
        CalendarService externalCalendar =
                new CalendarAdapter(new ExternalCalendar());

        CalendarService legacyCalendar =
                new LegacyCalendarAdapter(new LegacyCalendar());

        // Observer
        AppointmentManager appointmentManager =
                new AppointmentManager();

        // Command Pattern: keeps a history of successful operations for Undo.
        CommandInvoker commandInvoker = new CommandInvoker();

        AppointmentLogObserver logObserver =
                new AppointmentLogObserver();

        appointmentManager.attach(
                new UserNotificationObserver()
        );

        appointmentManager.attach(logObserver);

        boolean running = true;

        while (running) {

            printMenu();

            System.out.print("Choose an option: ");

            int choice = readInt(input);

            switch (choice) {

                case 1:

                    showConsultations(factories);
                    break;

                case 2:

                    addAppointment(
                            input,
                            factories,
                            appointmentManager,
                            externalCalendar,
                            legacyCalendar,
                            commandInvoker
                    );
                    break;

                case 3:

                    cancelAppointment(
                            input,
                            appointmentManager,
                            commandInvoker
                    );
                    break;

                case 4:

                    showAppointments(appointmentManager);
                    break;

                case 5:

                    showLogs(logObserver);
                    break;

                case 6:

                    running = false;

                    System.out.println(
                            "Thank you for using the system."
                    );
                    break;

                case 7:

                    if (commandInvoker.undoLastCommand()) {
                        System.out.println("Last action undone successfully.");
                    }
                    break;

                default:

                    System.out.println(
                            "Invalid choice. Please try again."
                    );
            }

            System.out.println();
        }

        input.close();
    }

    // Display Main Menu
    private static void printMenu() {

        System.out.println("========================================");

        System.out.println(
                "   ENGINEERING CONSULTATION SYSTEM"
        );

        System.out.println("========================================");

        System.out.println("1. View Consultation Types");

        System.out.println("2. Add Appointment");

        System.out.println("3. Cancel Appointment");

        System.out.println("4. View All Appointments");

        System.out.println("5. View Notification Logs");

        System.out.println("6. Exit");

        System.out.println("7. Undo Last Action");
    }

    // Factory Method
    private static void showConsultations(
            List<ConsultationFactory> factories) {

        if (factories.isEmpty()) {

            System.out.println(
                    "No consultation factories were found."
            );

            return;
        }

        System.out.println("Available consultation types:");

        for (int i = 0; i < factories.size(); i++) {

            Consultation consultation =
                    factories.get(i).createConsultation();

            System.out.println(
                    (i + 1) + ". "
                    + consultation.getType()
                    + " - "
                    + consultation.getPrice()
                    + " SAR"
            );
        }
    }

    // Add Appointment
    private static void addAppointment(
            Scanner input,
            List<ConsultationFactory> factories,
            AppointmentManager manager,
            CalendarService externalCalendar,
            CalendarService legacyCalendar,
            CommandInvoker commandInvoker) {

        if (factories.isEmpty()) {

            System.out.println(
                    "No consultation types are available."
            );

            return;
        }

        showConsultations(factories);

        System.out.print("Choose consultation type: ");

        int typeChoice = readInt(input);

        if (typeChoice < 1 ||
                typeChoice > factories.size()) {

            System.out.println(
                    "Invalid consultation choice."
            );

            return;
        }

        Consultation consultation =
                factories.get(typeChoice - 1)
                        .createConsultation();

        System.out.print(
                "Enter date (YYYY-MM-DD): "
        );

        String date = input.nextLine().trim();

        System.out.print(
                "Enter time (HH:MM): "
        );

        String time = input.nextLine().trim();

        System.out.println("Choose calendar:");

        System.out.println("1. External Calendar");

        System.out.println("2. Legacy Calendar");

        System.out.print("Your choice: ");

        int calendarChoice = readInt(input);

        CalendarService selectedCalendar;

        if (calendarChoice == 1) {

            selectedCalendar = externalCalendar;

        } else if (calendarChoice == 2) {

            selectedCalendar = legacyCalendar;

        } else {

            System.out.println(
                    "Invalid calendar choice."
            );

            return;
        }

        AddAppointmentCommand command = new AddAppointmentCommand(
                manager,
                consultation.getType(),
                date,
                time,
                selectedCalendar
        );

        if (commandInvoker.executeCommand(command)) {
            Appointment appointment = command.getCreatedAppointment();
            System.out.println(
                    "Appointment created. Reference ID: "
                    + appointment.getId()
            );
        } else {
            System.out.println("Could not create the appointment.");
        }
    }

    // Cancel Appointment
    private static void cancelAppointment(
            Scanner input,
            AppointmentManager manager,
            CommandInvoker commandInvoker) {

        showAppointments(manager);

        if (manager.getAppointments().isEmpty()) {

            return;
        }

        System.out.print(
                "Enter appointment ID to cancel: "
        );

        int id = readInt(input);

        CancelAppointmentCommand command =
                new CancelAppointmentCommand(manager, id);

        if (commandInvoker.executeCommand(command)) {
            System.out.println("Appointment cancelled.");
        } else {
            System.out.println(
                    "Appointment ID not found. "
                    + "No notification was sent."
            );
        }
    }

    // Display Appointments
    private static void showAppointments(
            AppointmentManager manager) {

        if (manager.getAppointments().isEmpty()) {

            System.out.println(
                    "There are no appointments."
            );

            return;
        }

        System.out.println("Appointments:");

        for (Appointment appointment :
                manager.getAppointments()) {

            System.out.println(appointment);
        }
    }

    // Display Notification Logs
    private static void showLogs(
            AppointmentLogObserver logObserver) {

        if (logObserver.getLogs().isEmpty()) {

            System.out.println(
                    "No notification logs yet."
            );

            return;
        }

        System.out.println("Notification logs:");

        for (String log : logObserver.getLogs()) {

            System.out.println("- " + log);
        }
    }

    // Read Integer Input
    private static int readInt(Scanner input) {

        String value = input.nextLine().trim();

        try {

            return Integer.parseInt(value);

        } catch (NumberFormatException exception) {

            return -1;
        }
    }
}