package io.practice2.cement;

import java.io.IOException;
import java.util.Map;

public interface ResultWriter {
    void write(Map<String, Double> results) throws IOException;
}
