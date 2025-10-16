public class Laptop extends Computer {
    private int batteryCapacity;
    private double weight;

    public Laptop(String model, String manufacturer, String operatingSystem, int batteryCapacity, double weight) {
        super(model, manufacturer, operatingSystem);
        this.batteryCapacity = batteryCapacity;
        this.weight = weight;
    }

    public String getModel() {
        return super.getModel();
    }

    public int getBatteryCapacity() {
        return this.batteryCapacity;
    }

    @Override
    public String getComputerType() {
        return "Computadora portátil";
    }

    @Override
    public int calculatePortabilityScore() {
        return (int) weight;
    }

}
