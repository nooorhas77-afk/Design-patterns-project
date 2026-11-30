public class CivilFactory extends ConsultationFactory {

    @Override
    public Consultation createConsultation() {
        return new CivilConsultation();
    }
}