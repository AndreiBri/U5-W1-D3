package entities;

import enums.OrderStatus;

import java.time.LocalTime;
import java.util.List;

public class Order {

    private int orderNumber;
    private OrderStatus status;
    private int seats;
    private LocalTime orderTime;
    private List<Object> items;
    private double coverPrice;

    public Order(int orderNumber, OrderStatus status, int seats, List<Object> items, double coverPrice) {
        this.orderNumber = orderNumber;
        this.status = status;
        this.seats = seats;
        this.items = items;
        this.coverPrice = coverPrice;
        this.orderTime = LocalTime.now();
    }

    public double getTotal() {
        double total = 0;

        for (Object item : items) {
            if (item instanceof Pizza) total += ((Pizza) item).getTotalPrice();
            if (item instanceof Drink) total += ((Drink) item).getPrice();
        }

        return total + seats * coverPrice;
    }

    public void printOrder() {
        System.out.println("\n=== ORDER ===");
        System.out.println("Total: " + getTotal());
    }
}