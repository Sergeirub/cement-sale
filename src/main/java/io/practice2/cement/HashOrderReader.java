package io.practice2.cement;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class HashOrderReader implements OrderReader {
    private String filePath;
    public HashOrderReader(String filePath) {
        this.filePath = filePath;
    }


    @Override
    public List<Order> read() throws IOException {
        Path path = Path.of(filePath);
        List<String> lines = Files.readAllLines(path);
        List<Order> orders = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.split("#");
            LocalDateTime orderTime = LocalDateTime.parse(parts[0]);
            String nameOrder = parts[1];
            int quantity = Integer.parseInt(parts[2]);
            Order order = new Order(orderTime, nameOrder, quantity);
            orders.add(order);
        }
        return orders;

    }

}
