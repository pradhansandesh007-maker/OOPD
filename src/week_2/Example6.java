package week_2;

class VehicleExample6 {
    void start() {
        System.out.println("Vehicle is starting.");
    }
}

class CarExample6 extends VehicleExample6 {

    @Override
    void start() {
        super.start();
        System.out.println("Car is starting.");
    }
}

public class Example6 {
    public static void main(String[] args) {

        CarExample6 c = new CarExample6();

        c.start();
    }
}
