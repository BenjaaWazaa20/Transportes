package mx.edu.itses.poo.ibmy.transportes;
public class Autobus extends Vehiculo{
    private int passengercapacity;
    private boolean climate;

    public Autobus(String brand, String model, int year, double maxSpeed) {
        super(brand, model, year, maxSpeed);
    }

    public Autobus(int passengercapacity, boolean climate, String brand, String model, int year, double maxSpeed) {
        super(brand, model, year, maxSpeed);
        this.passengercapacity = passengercapacity;
        this.climate = climate;
    }
    public void opendoors(){
        System.out.println(this.brand+
                        ""+this.model+
                        " "+this.year+
                        " con capacidad de pasajeros de: "+
                        ""+this.passengercapacity+
                        " esta abriendo las puertaas");
    }
    public void price(){
        System.out.println(this.brand+
                        ""+this.model+
                        " "+this.year+
                        " con capacidad de pasajeros de: "+
                        ""+this.passengercapacity+
                        " cobrara el pasaje");
    }
}
