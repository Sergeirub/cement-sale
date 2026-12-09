package io.practice2.cement;

import java.io.IOException;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Files;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class PipeOrderReader implements OrderReader{
   private String filePath;
   public PipeOrderReader(String filePath){
       this.filePath = filePath;
   }
    @Override
    public List<Order> read() throws IOException {
        Path path = Path.of(filePath);
        List<String> lines = Files.readAllLines(path);
        List<Order> orders = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.split("\\|");
            LocalDateTime orderTime = LocalDateTime.parse(parts[0]);
            String nameOrder = parts[1];
            int quantity = Integer.parseInt(parts[2]);
            Order order = new Order(orderTime, nameOrder, quantity);
            orders.add(order);
    }

        return orders;
    }
}