public class ElectricalConsultation implements Consultation {

    @Override
    public String getType() {
        return "Electrical Engineering";
    }

    @Override
    public double getPrice() {
        return 250.0;
    }
}