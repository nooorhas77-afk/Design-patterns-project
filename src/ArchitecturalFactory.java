public class ArchitecturalFactory extends ConsultationFactory {

    @Override
    public Consultation createConsultation() {
        return new ArchitecturalConsultation();
    }
}