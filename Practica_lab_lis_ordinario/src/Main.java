import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws Exception{
        Computer dsk = new Desktop("2020", "IBM", "Linux", 5.0);
        Computer lpt = new Laptop("2024", "HP", "Win", 9000, 1.5);
        Computer ntb = new Notebook("2022", "Apple", "MacOS", 8000, 2.0);

        ArrayList<Computer> computers = new ArrayList<>();

        computers.add(dsk);
        computers.add(lpt);
        computers.add(ntb);

        System.out.println("No." + "\t" + "Modelo" + "\t" + "Marca" + "\t" + "SO" + "\t" + "Tipo");
        for (Computer c: computers){
            int i = 1;
            System.out.println(i++ + "\t" + c.getModel() + "\t" + c.getManufacturer() + "\t" + c.getOperatingSystem() + "\t" + c.getComputerType());
        }

    }
}
