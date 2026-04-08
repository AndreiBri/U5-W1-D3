package entities;

import enums.TableStatus;
import org.springframework.context.annotation.Bean;

public class Table {
    private int number;
    private int maxSeats;
    private TableStatus status;

    public Table(int number, int maxSeats, TableStatus status) {
        this.number = number;
        this.maxSeats = maxSeats;
        this.status = status;
    }

    @Bean
    public Table table() {
        return new Table(1, 4, TableStatus.LIBERO);
    }

    public int getNumber() {
        return number;
    }

    public int getMaxSeats() {
        return maxSeats;
    }

    public TableStatus getStatus() {
        return status;
    }

    public void printDetails() {
        System.out.println("Table " + number + " | Max seats: " + maxSeats + " | Status: " + status);
    }
}
