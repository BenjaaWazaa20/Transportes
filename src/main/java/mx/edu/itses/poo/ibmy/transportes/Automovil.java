package mx.edu.itses.poo.ibmy.transportes;
public class Automovil extends Vehiculo{
    private String fueltype;
    private int numdoors;

    public Automovil(String brand, String model, int year, double maxSpeed) {
        super(brand, model, year, maxSpeed);
    }

    public Automovil(String fueltype, int numdoors, String brand, String model, int year, double maxSpeed) {
        super(brand, model, year, maxSpeed);
        this.fueltype = fueltype;
        this.numdoors = numdoors;
    }
    
    public void opentrunk(){
        System.out.println(this.brand+""+this.model+""+this.year+" abriendo el maletero");
    }
    public void useclimate(){
        System.out.println(this.brand+""+this.model+""+this.year+" encendiendo el clima");
    }
    
}
