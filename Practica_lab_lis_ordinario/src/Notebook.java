public final class Notebook extends Laptop{

    public Notebook(String model, String manufacturer, String operatingSystem, int batteryCapacity, double weight){
        super(model, manufacturer, operatingSystem, batteryCapacity, weight);
    }
    @Override
    public int calculatePortabilityScore() {
        return super.getBatteryCapacity();
    }

    @Override
    public String getComputerType() {
        return "Computadora portátil: NOTEBOOK";
    }

}
