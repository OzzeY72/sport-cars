package ua.edu.znu.sport_cars;

import java.util.ArrayList;
import java.util.List;

/**
 * Main class, with application logic
 */
public class Main {

     static void main(String[] args) {
        /**
        * Creates cars array to store all cars
        */
        List<Car> cars = new ArrayList<>();

        /**
        * Creates NormalCars with some field's values
        */
        cars.add(new NormalCar(20000, 2018, 60000));
        cars.add(new NormalCar(15000, 2015, 12000));

        /**
        * Creates SportsCar with some field's values
        */
        cars.add(new SportsCar(50000, 2020, 30000));
        cars.add(new SportsCar(80000, 2022, 10000));

        /**
         * Lambda for normal auto:
         * price = base - 1000 * years - 500 * (mile/10000)
         */
        ListValue<NormalCar> normalPrice = car ->
                car.getBasePrice()
                        - 1000 * (2026 - car.getYear())
                        - 500 * (car.getMileage() / 10000);

        /**
         * Lambda for sport auto:
         * price = base - 1000 * years - 500 * (mile/10000)
         * + 250 * years
         */
        ListValue<SportsCar> sportsPrice = car ->
                car.getBasePrice()
                        - 1000 * (2026 - car.getYear())
                        - 500 * (car.getMileage() / 10000)
                        + 250 * (2026 - car.getYear());

         /**
          * Iterate car's list and calculate prices and print them
          */
        for (Car car : cars) {

            if (car instanceof SportsCar) {
                double price = sportsPrice.calculate((SportsCar) car);
                System.out.println("Sports car price: " + price);
            } else {
                double price = normalPrice.calculate((NormalCar) car);
                System.out.println("Normal car price: " + price);
            }
        }
    }
}