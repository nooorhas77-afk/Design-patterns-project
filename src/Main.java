
import java.util.Scanner;
import java.util.ServiceLoader;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        List<ConsultationFactory> factories = new ArrayList<>();

        ServiceLoader.load(ConsultationFactory.class)
            .forEach(factories::add);

        System.out.println("Engineering Consultation System");
        System.out.println("--------------------------------");

        for (int i = 0; i < factories.size(); i++) {

            Consultation consultation =
                factories.get(i).createConsultation();

            System.out.println((i + 1) + ". "
                + consultation.getType());
        }

        System.out.print("Choose consultation type: ");

        if (input.hasNextInt()) {

            int choice = input.nextInt();

            if (choice >= 1 && choice <= factories.size()) {

                Consultation consultation =
                    factories.get(choice - 1).createConsultation();

                System.out.println("Consultation Details:");
                System.out.println("Type: " + consultation.getType());
                System.out.println("Price: "
                    + consultation.getPrice() + " SAR");

            } else {
                System.out.println("Invalid choice.");
            }

        } else {
            System.out.println("Invalid input.");
        }

        input.close();
    }
}
