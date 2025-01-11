public class Car {
    private String brand;
    private String model;
    private int year;


    private static int totalCars = 0;


    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;


        totalCars++;
    }

    // Геттеры
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }


    public static int getTotalCars() {
        return totalCars;
    }

    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                '}';
    }


    public static void main(String[] args) {
        Car car1 = new Car("Toyota", "Camry", 2020);
        Car car2 = new Car("Honda", "Civic", 2021);
        Car car3 = new Car("Ford", "Mustang", 2022);


        System.out.println(car1);
        System.out.println(car2);
        System.out.println(car3);


        System.out.println("Общее количество машин: " + Car.getTotalCars());
    }
}



