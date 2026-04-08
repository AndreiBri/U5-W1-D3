package u5_w1.demo;

import entities.Menu;
import entities.Order;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication(scanBasePackages = {"u5_w1.demo", "config", "entities"})
public class DemoApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(DemoApplication.class, args);

        Menu menu = context.getBean(Menu.class);
        menu.printMenu();

        Order order = context.getBean(Order.class);
        order.printOrder();
    }
}