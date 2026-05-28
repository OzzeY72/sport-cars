package ua.edu.znu.sport_cars;

/**
 * Defining regular car fields and methods
 */
public class Car {

    protected double basePrice;
    protected int year;
    protected int mileage;

    public Car(double basePrice, int year, int mileage) {
        this.basePrice = basePrice;
        this.year = year;
        this.mileage = mileage;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public int getYear() {
        return year;
    }

    public int getMileage() {
        return mileage;
    }
}