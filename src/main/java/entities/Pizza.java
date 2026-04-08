package entities;

import java.util.List;

public class Pizza extends MenuItem {
    private int baseCalories;
    private double basePrice;
    private List<Topping> toppings;

    public Pizza(String name, int baseCalories, double basePrice, List<Topping> toppings) {
        super(name);
        this.baseCalories = baseCalories;
        this.basePrice = basePrice;
        this.toppings = toppings;
    }

    public int getTotalCalories() {
        return baseCalories + toppings.stream().mapToInt(Topping::getCalories).sum();
    }

    public double getTotalPrice() {
        return basePrice + toppings.stream().mapToDouble(Topping::getPrice).sum();
    }

    @Override
    public void printDetails() {
        System.out.print(getName() + " (");

        for (int i = 0; i < toppings.size(); i++) {
            System.out.print(toppings.get(i).getName());
            if (i < toppings.size() - 1) {
                System.out.print(", ");
            }
        }

        System.out.println(") - Calories: " + getTotalCalories() + ", Price: " + getTotalPrice());
    }
}