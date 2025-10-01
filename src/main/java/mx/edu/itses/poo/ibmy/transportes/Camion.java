package mx.edu.itses.poo.ibmy.transportes;
public class Camion extends Vehiculo{
    private double loadcapacity;
    private int numaxles;

    public Camion(String brand, String model, int year, double maxSpeed) {
        super(brand, model, year, maxSpeed);
    }

    public Camion(double loadcapacity, int numaxles, String brand, String model, int year, double maxSpeed) {
        super(brand, model, year, maxSpeed);
        this.loadcapacity = loadcapacity;
        this.numaxles = numaxles;
    }
    public void loadmerchandise(){
        System.out.println(this.brand+
                        ""+this.model+
                        " "+this.year+
                        " con capacidad de: "+
                        ""+this.loadcapacity+
                        " esta cargando mercancia");
    }
    public void downloadmerchandise(){
        System.out.println(this.brand+
                        ""+this.model+
                        " "+this.year+
                        " con capacidad de: "+
                        ""+this.loadcapacity+
                        " esta descargando mercancia");
    }
}
