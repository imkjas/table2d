package com.ecc.table;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class TableUtils {
    private static final Random random = new Random();

    public static String generateRandomString(int length) {
        int minAscii = 33;
        int maxAscii = 126;
        int range = maxAscii - minAscii + 1;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append((char)(minAscii + random.nextInt(range)));
        }
        return sb.toString();
    }

    public static List<Cell> generateRandomRow(int cellCount) {
        List<Cell> row = new ArrayList<>();
        for (int i = 0; i < cellCount; i++) {
            row.add(new Cell(generateRandomString(3), generateRandomString(3)));
        }
        return row;
    }

    public static Table generateRandomTable(int rows, int minCols, int maxCols) {
        List<List<Cell>> tableRows = new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            int cols = randomInt(minCols, maxCols);
            tableRows.add(generateRandomRow(cols));
        }
        return new Table(tableRows);
    }

    public static int countOccurrences(String text, String pattern) {
        int count = 0;
        for (int i = 0; i <= text.length() - pattern.length(); i++) {
            if (text.substring(i, i + pattern.length()).equals(pattern)) count++;
        }
        return count;
    }

    public static String promptAsciiString(Scanner scanner, String label) {
        while (true) {
            System.out.print(label);
            String input = scanner.nextLine().trim();
            if (Cell.isValidAscii(input)) return input;
            System.out.println("Invalid input. Must be exactly 3 ASCII characters.");
        }
    }

    public static int promptIndex(Scanner scanner, int max, String message) {
        while (true) {
            System.out.print(message);
            try {
                int index = Integer.parseInt(scanner.nextLine()) - 1;
                if (index >= 0 && index < max) return index;
            } catch (NumberFormatException ignored) {}
            System.out.println("Invalid input. Try again.");
        }
    }

    public static int promptPositiveInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            try {
                int val = Integer.parseInt(scanner.nextLine());
                if (val > 0) return val;
            } catch (NumberFormatException ignored) {}
            System.out.println("Invalid input. Must be a positive integer.");
        }
    }

    public static int randomInt(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }
}
