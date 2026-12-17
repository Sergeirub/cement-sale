package io.practice2.writer;

import java.io.IOException;
import java.util.Map;
import java.nio.file.Path;
import java.nio.file.Files;
import java.util.List;
import java.util.ArrayList;

public class FileResultWriter implements ResultWriter {

    @Override
    public void write(Map<String, Double> results, String filePath) throws IOException {
        Path path = Path.of(filePath);
        List<String> lines = new ArrayList<>();

        for (Map.Entry<String, Double> entry : results.entrySet()) {
            lines.add(entry.getKey() + " - " + entry.getValue());
        }

        Files.write(path, lines);
    }
}
