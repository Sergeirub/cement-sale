package io.practice2.cement;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FileResultWriter implements ResultWriter {
    private String filePath;
    public FileResultWriter(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void write(Map<String, Double> results) throws IOException {
        Path path = Path.of(filePath);
        List<String> lines = new ArrayList<>();
        for (Map.Entry<String, Double> entry : results.entrySet()) {
            lines.add(entry.getKey() + " - "  + entry.getValue());
        }
        Files.write(path, lines);
    }
}
