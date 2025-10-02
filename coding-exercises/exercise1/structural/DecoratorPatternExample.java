package structural;

// Component interface
interface Car {
    void assemble();
}

// Concrete Component
class BasicCar implements Car {
    @Override
    public void assemble() {
        System.out.print("Basic Car.");
    }
}

// Decorator
abstract class CarDecorator implements Car {
    protected Car car;

    public CarDecorator(Car car) {
        this.car = car;
    }

    @Override
    public void assemble() {
        car.assemble();
    }
}

// Concrete Decorators
class GPSDecorator extends CarDecorator {
    public GPSDecorator(Car car) {
        super(car);
    }

    @Override
    public void assemble() {
        super.assemble();
        System.out.print(" Adding GPS.");
    }
}

class AirConditionerDecorator extends CarDecorator {
    public AirConditionerDecorator(Car car) {
        super(car);
    }

    @Override
    public void assemble() {
        super.assemble();
        System.out.print(" Adding Air Conditioner.");
    }
}

public class DecoratorPatternExample {
    public static void main(String[] args) {
        Car basicCar = new BasicCar();
        Car carWithGPS = new GPSDecorator(basicCar);
        Car carWithGPSAndAC = new AirConditionerDecorator(carWithGPS);

        carWithGPSAndAC.assemble();
        System.out.println();
    }
}