package ua.edu.znu.sport_cars;

@FunctionalInterface
public interface ListValue<T> {
    /*
    * Calculate price for given item
    */
    double calculate(T item);
}
