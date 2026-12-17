package io.practice2.writer;

import java.io.IOException;
import java.util.Map;

public interface ResultWriter {

    void write(Map<String, Double> results, String filePath) throws IOException;
}