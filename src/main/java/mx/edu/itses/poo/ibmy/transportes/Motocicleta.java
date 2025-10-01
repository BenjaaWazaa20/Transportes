package mx.edu.itses.poo.ibmy.transportes;
public class Motocicleta extends Vehiculo{
    private double displacement;
    private boolean trunk;

    public Motocicleta(String brand, String model, int year, double maxSpeed) {
        super(brand, model, year, maxSpeed);
    }

    public Motocicleta(double displacement, boolean trunk, String brand, String model, int year, double maxSpeed) {
        super(brand, model, year, maxSpeed);
        this.displacement = displacement;
        this.trunk = trunk;
    }
    public void wheelie(){
        System.out.println(this.brand+
                        ""+this.model+
                        ""+this.year+
                        " "+this.displacement+
                        " haciendo caballito");
    }
    public void handlebar(){
        System.out.println(this.brand+
                        ""+this.model+
                        ""+this.year+
                        " "+this.displacement+
                        " plego el manillar");
    }
}
