package io.practice2;

import io.practice2.cement.CementSaleCalculator;
import io.practice2.cement.FileResultWriter;
import io.practice2.cement.Order;
import io.practice2.cement.OrderReader;
import io.practice2.cement.OrderReaderFactory;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException {

        OrderReader reader = OrderReaderFactory.create();

        List<Order> orders = reader.read();

        CementSaleCalculator calculator =
                new CementSaleCalculator(1.0, 50, 5);

        Map<String, Double> results = calculator.calculate(orders);

        FileResultWriter writer = new FileResultWriter("result.txt");

        writer.write(results);
    }
}