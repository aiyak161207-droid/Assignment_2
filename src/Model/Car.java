package Model;

public class Car extends Vehicle {

    private int numberOfDoors;

    public Car(String model, int year, double basePrice, int numberOfDoors) {
        super(model, year, basePrice);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public double calculateInsuranceFee() {
        int age = getAge(java.time.Year.now().getValue());
        return basePrice * 0.05 + age * 20;
    }

    @Override
    public void performService() {
        System.out.println("Car " + model + ": oil change and inspection performed.");
    }

    @Override
    public int getServiceIntervalKm() {
        return 15_000;
    }
}

