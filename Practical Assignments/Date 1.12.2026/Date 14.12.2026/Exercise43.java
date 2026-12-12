class Car {
    public String brand;
    public String model;
    public int year;

    public void displayDetails() {
        System.out.println(year + " " + brand + " " + model);
    }
}

public class Exercise43 {
    public static void main(String[] args) {
        Car car1 = new Car();
        car1.brand = "Toyota";
        car1.model = "Corolla";
        car1.year = 2022;

        Car car2 = new Car();
        car2.brand = "Honda";
        car2.model = "Civic";
        car2.year = 2024;

        car1.displayDetails();
        car2.displayDetails();
    }
}
