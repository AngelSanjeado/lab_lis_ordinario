public class Desktop extends Computer{
    private double caseHeight;

    public Desktop(String model, String manufacturer, String operatingSystem, double caseHeight){
        super(model, manufacturer, operatingSystem);
        this.caseHeight = caseHeight;
    }

    @Override
    public String getComputerType(){
        return "computadora de escritorio";
    }

    @Override
    public int calculatePortabilityScore() {
        return (int) (5 + (caseHeight/20));
    }
}
