public class ElectricalFactory extends ConsultationFactory {

    @Override
    public Consultation createConsultation() {
        return new ElectricalConsultation();
    }
}