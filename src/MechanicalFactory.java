public class MechanicalFactory extends ConsultationFactory {

    public Consultation createConsultation() {
        return new MechanicalConsultation();
    }
}