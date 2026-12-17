package io.practice2.reader;

import io.practice2.model.Order;

import java.io.IOException;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class PipeOrderReader implements OrderReader {

    @Override
    public boolean supports(String filePath) throws IOException {
        Path path = Path.of(filePath);
        List<String> lines = Files.readAllLines(path);

        for (String line : lines) {
            if (!line.isBlank()) {
                return line.contains("|") && !line.contains("#");
            }
        }

        return false;
    }

    @Override
    public List<Order> read(String filePath) throws IOException {
        Path path = Path.of(filePath);
        List<String> lines = Files.readAllLines(path);
        List<Order> orders = new ArrayList<>();

        for (String line : lines) {
            if (line.isBlank()) {
                continue;
            }

            String[] parts = line.split("\\|");

            LocalDateTime orderTime = LocalDateTime.parse(parts[0]);
            String nameOrder = parts[1];
            int quantity = Integer.parseInt(parts[2]);

            orders.add(new Order(orderTime, nameOrder, quantity));
        }

        return orders;
    }
}