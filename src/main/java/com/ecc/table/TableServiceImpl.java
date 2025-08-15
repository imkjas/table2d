package com.ecc.table;

import java.util.List;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import java.io.IOException;

public class TableServiceImpl implements TableService {
    public static final String CELL_ARROW = "\u21D4";
    public static final String CHANGE_ARROW = "\u2192";

    private Table table;
    private final FileHandler fileHandler;
    private final Scanner scanner = new Scanner(System.in);

    public TableServiceImpl(Table table, FileHandler fileHandler) {
        this.table = table;
        this.fileHandler = fileHandler;
    }

    @Override
    public void searchTable() {
        System.out.print("Search: ");
        String searchValue = scanner.nextLine().trim();

        if (searchValue.length() < 1 || searchValue.length() > 3) {
            System.out.println("Search value must be 1 to 3 characters.");
            return;
        }

        boolean found = false;
        for (int i = 0; i < table.rowCount(); i++) {
            List<Cell> row = table.getRow(i);
            for (int j = 0; j < row.size(); j++) {
                Cell cell = row.get(j);
                int occurrences = TableUtils.countOccurrences(cell.getKey(), searchValue) +
                                  TableUtils.countOccurrences(cell.getValue(), searchValue);
                if (occurrences > 0) {
                    System.out.println(occurrences + " occurrence/s at [" + (i+1) + "," + (j+1) + "] "
                        + "(Key: " + cell.getKey() + ", Value: " + cell.getValue() + ")");
                    found = true;
                }
            }
        }

        if (!found) System.out.println("No occurrences found.");
    }

    @Override
    public void editTable() {
        int rowIndex = TableUtils.promptIndex(scanner, table.rowCount(), "Enter row number to edit: ");
        int colIndex = TableUtils.promptIndex(scanner, table.columnCount(rowIndex), "Enter column number to edit: ");

        Cell targetCell = table.getCell(rowIndex, colIndex);
        System.out.println("Current Cell: [ " + targetCell.getKey() + " " + CELL_ARROW + " " + targetCell.getValue() + " ]");

        while (true) {
            System.out.println("What do you want to edit?");
            System.out.println("1. Key");
            System.out.println("2. Value");
            System.out.println("3. Both");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    String newKey = TableUtils.promptAsciiString(scanner, "New Key: ");
                    if (newKey.equals(targetCell.getKey())) {
                        System.out.println("Key unchanged.");
                        return;
                    }
                    System.out.println("Key updated: " + targetCell.getKey() + " " + CHANGE_ARROW + " " + newKey);
                    targetCell.setKey(newKey);
                    saveChanges();
                    return;
                }
                case "2" -> {
                    String newValue = TableUtils.promptAsciiString(scanner, "New Value: ");
                    if (newValue.equals(targetCell.getValue())) {
                        System.out.println("Value unchanged.");
                        return;
                    }
                    System.out.println("Value updated: " + targetCell.getValue() + " " + CHANGE_ARROW + " " + newValue);
                    targetCell.setValue(newValue);
                    saveChanges();
                    return;
                }
                case "3" -> {
                    String newKey = TableUtils.promptAsciiString(scanner, "New Key: ");
                    String newValue = TableUtils.promptAsciiString(scanner, "New Value: ");
                    if (newKey.equals(targetCell.getKey()) && newValue.equals(targetCell.getValue())) {
                        System.out.println("Both unchanged.");
                        return;
                    }
                    System.out.println("Cell updated: " + targetCell + " " + CHANGE_ARROW + newKey + CELL_ARROW + newValue);
                    targetCell.setKey(newKey);
                    targetCell.setValue(newValue);
                    saveChanges();
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    @Override
    public void addRow() {
        int insertIndex = TableUtils.promptIndex(scanner, table.rowCount() + 1, "Enter row number to insert: ");
        int cellCount = TableUtils.promptPositiveInt(scanner, "Number of cells: ");

        List<Cell> newRow = TableUtils.generateRandomRow(cellCount);
        table.addRow(insertIndex, newRow);

        System.out.println("New row inserted at position " + (insertIndex+1));
        printTable();
        saveChanges();
    }

    @Override
    public void sortTable() {
        int rowIndex = TableUtils.promptIndex(scanner, table.rowCount(), "Enter row number to sort: ");

        boolean ascending;
        while (true) {
            System.out.print("Sort order (asc/desc): ");
            String order = scanner.nextLine().trim().toLowerCase();
            if (order.equals("asc")) { ascending = true; break; }
            if (order.equals("desc")) { ascending = false; break; }
            System.out.println("Invalid input.");
        }

        List<Cell> row = table.getRow(rowIndex);
        row.sort(Comparator.comparing((Cell c) -> c.getKey() + c.getValue()));
        if (!ascending) Collections.reverse(row);

        System.out.println("Row sorted " + (ascending ? "ascending" : "descending"));
        printTable();
        saveChanges();
    }

    @Override
    public void printTable() {
        System.out.println();
        for (int i = 0; i < table.rowCount(); i++) {
            System.out.print("Row " + (i+1) + ": ");
            for (Cell cell : table.getRow(i)) {
                System.out.print("[ " + cell.getKey() + " " + CELL_ARROW + " " + cell.getValue() + " ]");
            }
            System.out.println();
        }
    }

    @Override
    public void resetTable() {
        int rows = TableUtils.promptPositiveInt(scanner, "Number of rows: ");
        int minCols = TableUtils.promptPositiveInt(scanner, "Minimum columns: ");
        int maxCols = TableUtils.promptPositiveInt(scanner, "Maximum columns: ");

        if (minCols > maxCols) {
            System.out.println("Min columns cannot exceed max columns.");
            return;
        }

        table = TableUtils.generateRandomTable(rows, minCols, maxCols);
        saveChanges();
        System.out.println("Table reset.");
        printTable();
    }

    private void saveChanges() {
        try {
            fileHandler.saveTable(table);
            System.out.println("Changes saved.");
        } catch (IOException e) {
            System.out.println("Failed to save changes: " + e.getMessage());
        }
    }
}
