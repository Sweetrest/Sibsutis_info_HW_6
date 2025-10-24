import java.time.Year;

public class Main {
    public static void main(String[] args) {
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2015, "Red", 15000, "A123BC"),
            new Car(2, "Toyota", "Corolla", 2018, "Blue", 12000, "B456CD"),
            new Car(3, "Honda", "Civic", 2017, "Black", 13000, "C789DE")
        };
        Car[] toyotas = getCarByBrend(cars, "Toyota");
        for (Car car : toyotas) {
            System.out.println(car.getBrand() + " " + car.getModel());
        }
        int currentYear = Year.now().getValue();
        Car[] oldToyotas = getCarByBrendAndYearOperational(cars, "Toyota", currentYear - 2015);
        for (Car car : oldToyotas) {
            System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getYear());
        }
    }

    public static Car[] getCarByBrend(Car[] cars, String brend) {
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equals(brend)) {
                count++;
            }
        }

        Car[] result = new Car[count];
        int i = 0;
        for (Car car : cars) {
            if (car.getBrand().equals(brend)) {
                result[i++] = car;
            }
        }
        return result;
    }

    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        int currentYear = Year.now().getValue();
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equals(brend) && (currentYear - car.getYear()) > years) {
                count++;
            }
        }
        Car[] result = new Car[count];
        int i = 0;
        for (Car car : cars) {
            if (car.getBrand().equals(brend) && (currentYear - car.getYear()) > years) {
                result[i++] = car;
            }
        }
        return result;
    }
}
