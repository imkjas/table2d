package com.ecc.table;

import java.util.Scanner;

public class TableMenu {
    private final TableService service;

    public TableMenu(TableService service) {
        this.service = service;
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Search");
            System.out.println("2. Edit");
            System.out.println("3. Add Row");
            System.out.println("4. Sort");
            System.out.println("5. Print");
            System.out.println("6. Reset");
            System.out.println("x. Exit");
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().toLowerCase();

            switch (choice) {
                case "1" -> service.searchTable();
                case "2" -> service.editTable();
                case "3" -> service.addRow();
                case "4" -> service.sortTable();
                case "5" -> service.printTable();
                case "6" -> service.resetTable();
                case "x" -> { System.out.println("Exiting..."); System.exit(0); }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
