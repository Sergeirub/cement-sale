package io.practice2.reader;

import io.practice2.model.Order;

import java.io.IOException;
import java.util.List;

public interface OrderReader {

    boolean supports(String filePath) throws IOException;

    List<Order> read(String filePath) throws IOException;
}