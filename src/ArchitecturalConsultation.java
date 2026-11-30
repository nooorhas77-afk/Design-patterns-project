public class ArchitecturalConsultation implements Consultation {

    @Override
    public String getType() {
        return "Architectural Engineering";
    }

    @Override
    public double getPrice() {
        return 300.0;
    }
}