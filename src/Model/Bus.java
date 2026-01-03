package Model;

public class Bus extends Vehicle {

    private int passengerCapacity;

    public Bus(String model, int year, double basePrice, int passengerCapacity) {
        super(model, year, basePrice);
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public double calculateInsuranceFee() {
        int age = getAge(java.time.Year.now().getValue());
        return basePrice * 0.08 + age * 50;
    }

    @Override
    public void performService() {
        System.out.println("Bus " + model + ": full technical service completed.");
    }

    @Override
    public int getServiceIntervalKm() {
        return 10_000;
    }
}
