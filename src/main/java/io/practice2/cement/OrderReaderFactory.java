package io.practice2.cement;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class OrderReaderFactory {
    public static OrderReader create() throws IOException {
        Path pipePath = Path.of("discount_day.txt");
        Path hashPath = Path.of("discount_day_without_ext");

        if (Files.exists(pipePath)) {
            return new PipeOrderReader("discount_day.txt");
        } else if (Files.exists(hashPath)) {
            return new HashOrderReader("discount_day_without_ext");
        } else {
            throw new IOException("Файлы заказов не найдены");
        }
    }
}
