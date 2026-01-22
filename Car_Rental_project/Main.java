import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Car {
    private String carId;
    private String brand;
    private String model;
    private double basePricePerDay;
    private boolean isAvailable;

    public Car(String carId, String brand, String model, double basePricePerDay) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.basePricePerDay = basePricePerDay;
        this.isAvailable = true;
    }

    public String getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public double calculatePrice(int rentalDays) {
        return basePricePerDay * rentalDays;
    }

    public void rent() {
        isAvailable = false;
    }

    public void returnCar() {
        isAvailable = true;
    }
}

class Customer {
    private String customerId;
    private String name;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }
}

class Rental {
    private Car car;
    private Customer customer;
    private int days;

    public Rental(Car car, Customer customer, int days) {
        this.car = car;
        this.customer = customer;
        this.days = days;
    }

    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getDays() {
        return days;
    }
}

class CarRentalSystem {

    private List<Car> cars;
    private List<Customer> customers;
    private List<Rental> rentals;

    public CarRentalSystem() {
        cars = new ArrayList<>();
        customers = new ArrayList<>();
        rentals = new ArrayList<>();
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public void rentCar(Car car, Customer customer, int days) {
        if (car.isAvailable()) {
            car.rent();
            rentals.add(new Rental(car, customer, days));
        } else {
            System.out.println("Car is not available.");
        }
    }

    public void returnCar(Car car) {
        car.returnCar();
        Rental removeRental = null;

        for (Rental rental : rentals) {
            if (rental.getCar() == car) {
                removeRental = rental;
                break;
            }
        }

        if (removeRental != null) {
            rentals.remove(removeRental);
            System.out.println("Car returned successfully.");
        } else {
            System.out.println("Car was not rented.");
        }
    }

    public void menu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n---- Car Rental System ----");
            System.out.println("1. Rent a Car");
            System.out.println("2. Return a Car");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("\n=== Rent a Car === \n");
                System.out.print("Enter your name: ");
                String customerName = sc.nextLine();

                System.out.println("\nAvailable Cars:");
                for (Car car : cars) {
                    if (car.isAvailable()) {
                        System.out.println(car.getCarId() + " - " + car.getBrand() + " " + car.getModel());
                    }
                }

                System.out.print("Enter Car ID: ");
                String carId = sc.nextLine();

                System.out.print("Enter rental days: ");
                int days = sc.nextInt();
                sc.nextLine();

                Customer newcustomer = new Customer("CUS" + (customers.size() + 1), customerName);
                addCustomer(newcustomer);

                Car selectedCar = null;
                for (Car car : cars) {
                    if (car.getCarId().equals(carId) && car.isAvailable()) {
                        selectedCar = car;
                        break;
                    }
                }

                if (selectedCar != null) {
                    double price = selectedCar.calculatePrice(days);
                    System.out.println("\n == Rental Information ===\ny");
                    System.out.println(" Customer ID :"+ newcustomer.getCustomerId());
                    System.out.println(" Customer Name :"+newcustomer.getName());
                    System.out.println(" Car :"+selectedCar.getBrand() + " " + selectedCar.getModel());
                    System.out.println(" Rental Days :"+ days);

                    System.out.println("Total Price: $" + price);

                    System.out.print("Confirm rental (Y/N): ");
                    String confirm = sc.nextLine();

                    if (confirm.equalsIgnoreCase("Y")) {
                        rentCar(selectedCar, newcustomer, days);
                        System.out.println("Car rented successfully.");
                    }
                } else {
                    System.out.println("Invalid car selection.");
                }
            }

            else if (choice == 2) {
                System.out.print("Enter Car ID to return: ");
                String carId = sc.nextLine();

                Car carToReturn = null;
                for (Car car : cars) {
                    if (car.getCarId().equals(carId) && !car.isAvailable()) {
                        carToReturn = car;
                        break;
                    }
                }

                if (carToReturn != null) {
                    returnCar(carToReturn);
                } else {
                    System.out.println("Invalid Car ID.");
                }
            }

            else if (choice == 3) {
                break;
            }

            else {
                System.out.println("Invalid choice.");
            }
        }

        System.out.println("Thank you for using Car Rental System!");
        sc.close();
    }
}

public class Main {
    public static void main(String[] args) {
        CarRentalSystem CarRentalSystem = new CarRentalSystem();

        Car car1 =(new Car("C1", "Toyota", "Innova", 3000));
        Car car2 =(new Car("C2", "Honda", "City", 2500));
        Car car3 =(new Car("C3", "Hyundai", "Creta", 2800));

        CarRentalSystem.addCar(car1);
        CarRentalSystem.addCar(car2);

        CarRentalSystem.menu();
    }
}
