package io.practice2;

import io.practice2.model.Order;
import io.practice2.reader.HashOrderReader;
import io.practice2.reader.OrderReader;
import io.practice2.reader.OrderReaderFactory;
import io.practice2.reader.PipeOrderReader;
import io.practice2.service.CementSaleCalculator;
import io.practice2.writer.FileResultWriter;
import io.practice2.writer.ResultWriter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {
        System.out.println("MAIN STARTED");

        Scanner scanner = new Scanner(System.in);

        List<OrderReader> readers = List.of(
                new PipeOrderReader(),
                new HashOrderReader()
        );

        OrderReaderFactory factory = new OrderReaderFactory(readers);

        List<Order> orders = new ArrayList<>();

        System.out.println("Введите путь к файлу заказов (или exit для завершения):");

        while (true) {
            String filePath = scanner.nextLine();

            if (filePath.equalsIgnoreCase("exit")) {
                break;
            }

            OrderReader reader = factory.create(filePath);
            orders.addAll(reader.read(filePath));

            System.out.println("Файл обработан. Введите следующий путь или exit:");
        }

        if (orders.isEmpty()) {
            System.out.println("Заказы не найдены.");
            scanner.close();
            return;
        }

        CementSaleCalculator calculator =
                new CementSaleCalculator(1.0, 50, 5);

        Map<String, Double> results = calculator.calculate(orders);

        System.out.println("Введите путь для сохранения результата:");
        String resultFile = scanner.nextLine();

        ResultWriter writer = new FileResultWriter();
        writer.write(results, resultFile);

        scanner.close();

        System.out.println("Результаты сохранены.");
    }
}