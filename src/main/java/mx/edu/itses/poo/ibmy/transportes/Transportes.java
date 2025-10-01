package mx.edu.itses.poo.ibmy.transportes;

public class Transportes {

    public static void main(String[] args) {
        Vehiculo v = new Vehiculo("Chevrolet ", "Suburban", 2017, 189.9);
        v.acelerate();
        v.stop();
        System.out.println("__________________________________________________________");
        Automovil a = new Automovil("Premium ", 4, "Toyota ", "Camry ", 2007, 265.9);
        a.opentrunk();
        a.useclimate();
        System.out.println("__________________________________________________________");
        Motocicleta m = new Motocicleta(300, false, "KTM ", "Duke ", 2010, 190);
        m.wheelie();
        m.handlebar();
        System.out.println("__________________________________________________________");
        Camion c = new Camion(37432, 8, " Volvo", " Angel", 2015, 120);
        c.loadmerchandise();
        c.downloadmerchandise();
        System.out.println("__________________________________________________________");
        Autobus l = new Autobus(34, true, "Mercedes", "A300", 2021, 150);
        l.opendoors();
        l.price();
        System.out.println("__________________________________________________________");
        System.out.println("Inegene😏😏");
        
    }
}
