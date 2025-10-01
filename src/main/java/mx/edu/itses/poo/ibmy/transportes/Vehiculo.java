package mx.edu.itses.poo.ibmy.transportes;
public class Vehiculo {
    String brand;
    String model;
    int year;
    double maxSpeed;    
    
    public Vehiculo(String brand, String model, int year, double maxSpeed) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.maxSpeed = maxSpeed;
    }
    public void acelerate(){
        System.out.println(this.brand+""+this.model+" esta acelerando");
    }
    public void stop(){
        System.out.println(this.brand+""+this.model+" esta frenando");
    }
    
    @Override
    public String toString() {
        return "brand=" + brand +
             ", model=" + model +
             ", year=" + year + 
             ", maxSpeed=" + maxSpeed;
    }
    
}
