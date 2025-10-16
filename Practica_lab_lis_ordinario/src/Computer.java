public abstract class Computer {
    private String model;
    private String manufacturer;
    private String operatingSystem;

    public Computer(String model, String manufacturer, String operatingSystem) {
        this.model = model;
        this.manufacturer = manufacturer;
        this.operatingSystem = operatingSystem;
    }

    public String getModel() {
        return this.model;
    }

    public String getManufacturer() {
        return this.manufacturer;
    }

    public String getOperatingSystem(){
        return this.operatingSystem;
    }
    public abstract String getComputerType();

    public abstract int calculatePortabilityScore();


}
