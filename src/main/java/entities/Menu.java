package entities;

import java.util.List;

public class Menu {
    private List<Pizza> pizzas;
    private List<Topping> toppings;
    private List<Drink> drinks;

    public Menu() {

    }

    public Menu(List<Pizza> pizzas, List<Topping> toppings, List<Drink> drinks) {
        this.pizzas = pizzas;
        this.toppings = toppings;
        this.drinks = drinks;
    }

    public List<Pizza> getPizzas() {
        return pizzas;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public List<Drink> getDrinks() {
        return drinks;
    }

    public void printMenu() {
        System.out.println("=== PIZZAS ===");
        for (Pizza pizza : pizzas) {
            pizza.printDetails();
        }

        System.out.println("\n=== TOPPINGS ===");
        for (Topping topping : toppings) {
            topping.printDetails();
        }

        System.out.println("\n=== DRINKS ===");
        for (Drink drink : drinks) {
            drink.printDetails();
        }
    }
}
