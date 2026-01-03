package app;

import Model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FleetApp {

    private final List<Vehicle> vehicles = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> printVehicles();
                case 2 -> addCar();
                case 3 -> addBus();
                case 4 -> showTotalInsurance();
                case 5 -> showOlderThan();
                case 6 -> performService();
                case 7 -> {
                    System.out.println("Exiting application.");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void printMenu() {
        System.out.println("""
                Fleet Management System
                1. Print all vehicles
                2. Add new car
                3. Add new bus
                4. Show total yearly insurance fees
                5. Show vehicles older than N years
                6. Perform service for all vehicles
                7. Quit
                """);
    }

    private void printVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet");
            return;
        }
        vehicles.forEach(System.out::println);
    }

    private void addCar() {
        System.out.print("Model: ");
        String model = scanner.nextLine();
        System.out.print("Year: ");
        int year = scanner.nextInt();
        System.out.print("Base price: ");
        double price = scanner.nextDouble();
        System.out.print("Number of doors: ");
        int doors = scanner.nextInt();
        scanner.nextLine();

        vehicles.add(new Car(model, year, price, doors));
    }

    private void addBus() {
        System.out.print("Model: ");
        String model = scanner.nextLine();
        System.out.print("Year: ");
        int year = scanner.nextInt();
        System.out.print("Base price: ");
        double price = scanner.nextDouble();
        System.out.print("Passenger capacity: ");
        int capacity = scanner.nextInt();
        scanner.nextLine();

        vehicles.add(new Bus(model, year, price, capacity));
    }

    private void showTotalInsurance() {
        double total = 0;
        for (Vehicle v : vehicles) {
            total += v.calculateInsuranceFee();
        }
        System.out.println("Total insurance fee: " + total);
    }

    private void showOlderThan() {
        System.out.print("Current year: ");
        int currentYear = scanner.nextInt();
        System.out.print("Age (N): ");
        int n = scanner.nextInt();
        scanner.nextLine();

        vehicles.stream()
                .filter(v -> v.getAge(currentYear) > n)
                .forEach(System.out::println);
    }

    private void performService() {
        for (Vehicle v : vehicles) {
            v.performService(); // полиморфизм
        }
    }

}
