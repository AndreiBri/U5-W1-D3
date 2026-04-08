package config;

import entities.*;
import enums.OrderStatus;
import enums.TableStatus;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class MenuConfig {

    // TOPPINGS
    @Bean
    public Topping cheese() {
        return new Topping("Cheese", 92, 0.69);
    }

    @Bean
    public Topping ham() {
        return new Topping("Ham", 35, 0.99);
    }

    @Bean
    public Topping pineapple() {
        return new Topping("Pineapple", 24, 0.79);
    }

    @Bean
    public Topping salami() {
        return new Topping("Salami", 86, 0.99);
    }

    @Bean
    public Topping onion() {
        return new Topping("Onion", 22, 0.69);
    }

    // PIZZAS
    @Bean
    public Pizza margherita() {
        return new Pizza("Margherita", 1104, 4.99, List.of(cheese()));
    }

    @Bean
    public Pizza hawaiian() {
        return new Pizza("Hawaiian", 1024, 6.49, List.of(cheese(), ham(), pineapple()));
    }

    @Bean
    public Pizza salamiPizza() {
        return new Pizza("Salami", 1160, 5.99, List.of(cheese(), salami()));
    }

    // DRINKS
    @Bean
    public Drink lemonade() {
        return new Drink("Lemonade", 0.33, 128, 1.29);
    }

    @Bean
    public Drink water() {
        return new Drink("Water", 0.5, 0, 1.29);
    }

    @Bean
    public Drink wine() {
        return new Drink("Wine", 0.75, 607, 7.49);
    }

    // MENU (auto inject ALL beans)
    @Bean
    public Menu menu(List<Pizza> pizzas, List<Topping> toppings, List<Drink> drinks) {
        return new Menu(pizzas, toppings, drinks);
    }

    // ORDER
    @Bean
    public Order order(
            @Qualifier("margherita") Pizza pizza,
            @Qualifier("wine") Drink drink,
            @Value("${cover.price}") Double coverPrice
    ) {
        return new Order(
                1,
                OrderStatus.IN_CORSO,
                2,
                Arrays.asList(pizza, drink),
                coverPrice
        );
    }

    // TABLE
    @Bean
    public Table table() {
        return new Table(1, 4, TableStatus.LIBERO);
    }
}