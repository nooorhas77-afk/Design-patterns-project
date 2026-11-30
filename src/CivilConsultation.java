public class CivilConsultation implements Consultation {

    @Override
    public String getType() {
        return "Civil Engineering";
    }

    @Override
    public double getPrice() {
        return 200.0;
    }
}