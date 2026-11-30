import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ConsultationFactory[] factories = {
            new CivilFactory(),
            new ElectricalFactory(),
            new ArchitecturalFactory()
        };

        System.out.println("Engineering Consultation System");
        System.out.println("--------------------------------");

        for (int i = 0; i < factories.length; i++) {
            Consultation consultation =
                factories[i].createConsultation();

            System.out.println((i + 1) + ". " 
                + consultation.getType());
        }

        System.out.print("Choose consultation type: ");

        if (input.hasNextInt()) {
            int choice = input.nextInt();

            if (choice >= 1 && choice <= factories.length) {

                Consultation consultation =
                    factories[choice - 1].createConsultation();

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
