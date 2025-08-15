package com.ecc.table;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    public static final String CELL_DELIMITER = "\u21D4"; // ⇔
    public static final String ROW_DELIMITER = "\u00B6";  // ¶

    private Path filePath;

    public FileHandler(Path filePath) {
        this.filePath = filePath;
    }

    public Table readTable() throws IOException {
        List<List<Cell>> table = new ArrayList<>();
        File file = filePath.toFile();

        List<String> lines = FileUtils.readLines(file, StandardCharsets.UTF_8);

        for (String line : lines) {
            if (line.trim().isEmpty()) continue;

            String[] cellTokens = line.split(ROW_DELIMITER);
            List<Cell> row = new ArrayList<>();
            for (String token : cellTokens) {
                String[] parts = token.split(CELL_DELIMITER);
                if (parts.length != 2) continue;
                row.add(new Cell(parts[0].trim(), parts[1].trim()));
            }
            table.add(row);
        }

        return new Table(table);
    }

    public void saveTable(Table table) throws IOException {
        List<String> lines = new ArrayList<>();
        for (List<Cell> row : table.getTable()) {
            List<String> cellStrings = new ArrayList<>();
            for (Cell cell : row) {
                cellStrings.add(cell.toString());
            }
            lines.add(String.join(ROW_DELIMITER, cellStrings));
        }

        File file = filePath.toFile();
        FileUtils.writeLines(file, StandardCharsets.UTF_8.name(), lines, false); // false = overwrite
    }

    public boolean fileExists() {
        return filePath.toFile().exists();
    }

    public Path getPath() {
        return filePath;
    }
}
