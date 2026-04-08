package runners;

import entities.Menu;
import entities.Order;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MyRunner implements CommandLineRunner {

    private final Menu menu;
    private final Order order;

    public MyRunner(Menu menu, Order order) {
        this.menu = menu;
        this.order = order;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== MENU ===");
        menu.printMenu();

        order.printOrder();
    }
}