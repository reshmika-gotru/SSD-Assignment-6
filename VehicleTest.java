// Superclass Vehicle
class Vehicle {
    public void forward() {
        System.out.println("The vehicle moves forward.");
    }

    public void reverse() {
        System.out.println("The vehicle moves backward.");
    }
}

// SUV subclass
class SUV extends Vehicle {
    @Override
    public void forward() {
        System.out.println("The SUV drives forward with strong traction.");
    }

    @Override
    public void reverse() {
        System.out.println("The SUV reverses carefully using rear sensors.");
    }
}

// SportsCar subclass
class SportsCar extends Vehicle {
    @Override
    public void forward() {
        System.out.println("The SportsCar accelerates forward at high speed!");
    }

    @Override
    public void reverse() {
        System.out.println("The SportsCar reverses quickly with precision.");
    }
}

// Hybrid subclass
class Hybrid extends Vehicle {
    @Override
    public void forward() {
        System.out.println("The Hybrid glides forward silently in electric mode.");
    }

    @Override
    public void reverse() {
        System.out.println("The Hybrid reverses while conserving fuel.");
    }
}

// Main class to test
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle mySUV = new SUV();
        Vehicle mySportsCar = new SportsCar();
        Vehicle myHybrid = new Hybrid();

        // Demonstrating polymorphism
        mySUV.forward();
        mySUV.reverse();

        mySportsCar.forward();
        mySportsCar.reverse();

        myHybrid.forward();
        myHybrid.reverse();
    }
}
