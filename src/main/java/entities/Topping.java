package entities;

public class Topping extends MenuItem {
    private int calories;
    private double price;

    public Topping(String name, int calories, double price) {
        super(name);
        this.calories = calories;
        this.price = price;
    }

    public int getCalories() {
        return calories;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public void printDetails() {
        System.out.println(getName() + " - Calories: " + calories + ", Price: " + price);
    }


}