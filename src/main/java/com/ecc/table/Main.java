package com.ecc.table;

import java.util.Scanner;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String filename = getFilename(scanner, args);

        if (!filename.endsWith(".txt")) filename += ".txt";

        Path filePath = Paths.get(filename);
        FileHandler fileHandler = new FileHandler(filePath);
        Table table;

        if (fileHandler.fileExists()) {
            try {
                table = fileHandler.readTable();
                System.out.println("File loaded successfully.");
            } catch (Exception e) {
                System.out.println("Error reading file. " + e.getMessage());
                return;
            }
        } else {
            System.out.println("File not found. Creating new table...");
            table = TableUtils.generateRandomTable(10, 2, 5);
            try { fileHandler.saveTable(table); } 
            catch (IOException e) { System.out.println("Failed to create file: " + e.getMessage()); return; }
        }

        TableService service = new TableServiceImpl(table, fileHandler);
        TableMenu menu = new TableMenu(service);

        service.printTable();
        menu.run();
    }

    private static String getFilename(Scanner scanner, String[] args) {
        if (args.length > 0) return args[0];
        String input = "";
        while (input.trim().isEmpty()) {
            System.out.print("Enter filename: ");
            input = scanner.nextLine();
        }
        return input;
    }
}