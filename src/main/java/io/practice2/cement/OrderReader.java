package io.practice2.cement;
import java.util.List;
import java.io.IOException;
public interface OrderReader {
    List<Order> read() throws IOException;
}
