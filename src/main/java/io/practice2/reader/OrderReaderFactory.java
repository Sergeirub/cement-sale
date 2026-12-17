package io.practice2.reader;

import java.io.IOException;
import java.util.List;

public class OrderReaderFactory {

    private final List<OrderReader> readers;

    public OrderReaderFactory(List<OrderReader> readers) {
        this.readers = readers;
    }

    public OrderReader create(String filePath) throws IOException {
        for (OrderReader reader : readers) {
            if (reader.supports(filePath)) {
                return reader;
            }
        }

        throw new IOException("Неизвестный формат файла: " + filePath);
    }
}