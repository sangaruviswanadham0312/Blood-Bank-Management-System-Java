package com.bloodbank;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class BloodBankApp {
    private static List<Donor> donors = new ArrayList<>();
    private static Map<String, Integer> bloodStock = new HashMap<>();
    private static int donorCounter = 101;
    public static void main(String[] args) {
        seedData();
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("=== Blood Bank Management System ===");
            System.out.println("1. Register New Donor");
            System.out.println("2. View All Donors");
            System.out.println("3. Search Donors by Blood Group");
            System.out.println("4. View Blood Stock Availability");
            System.out.println("5. Donate Blood (Add Units)");
            System.out.println("6. Request Blood (Issue Units)");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> registerDonor(scanner);
                case 2 -> viewDonors();
                case 3 -> searchByBloodGroup(scanner);
                case 4 -> viewBloodStock();
                case 5 -> donateBlood(scanner);
                case 6 -> requestBlood(scanner);
                case 7 -> System.out.println("Thank you for using Blood Bank Management System!");
                default -> System.out.println("Invalid choice. Try again.\n");
            }
        } while (choice != 7);

        scanner.close();
    }
    private static void seedData() {
        String[] groups = {"A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"};
        for (String g : groups) {
            bloodStock.put(g, 5); // Initial stock: 5 units each
        }
        bloodStock.put("O+", 12);
        bloodStock.put("A+", 8);

        donors.add(new Donor("D" + donorCounter++, "Rahul Verma", "O+", "9876543210", "Hyderabad"));
        donors.add(new Donor("D" + donorCounter++, "Sneha Reddy", "A+", "9123456780", "Secunderabad"));
        donors.add(new Donor("D" + donorCounter++, "Karthik Rao", "B+", "9988776655", "Hyderabad"));
    }

    private static void registerDonor(Scanner scanner) {
        System.out.print("Enter Donor Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Blood Group (e.g., O+, A-, AB+): ");
        String group = scanner.nextLine().trim().toUpperCase();
        if (!bloodStock.containsKey(group)) {
            System.out.println("Invalid blood group! Allowed: A+, A-, B+, B-, O+, O-, AB+, AB-\n");
            return;
        }
        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine().trim();
        System.out.print("Enter City: ");
        String city = scanner.nextLine().trim();
        String id = "D" + donorCounter++;
        donors.add(new Donor(id, name, group, phone, city));
        System.out.println("Donor registered successfully! Assigned ID: " + id + "\n");
    }
    private static void viewDonors() {
        if (donors.isEmpty()) {
            System.out.println("\nNo donors registered yet.\n");
            return;
        }
        System.out.println("\n--- Registered Donors ---");
        System.out.println("ID     | Name               | Group | Phone        | City");
        System.out.println("--------------------------------------------------------------");
        for (Donor d : donors) {
            System.out.println(d);
        }
        System.out.println();
    }
    private static void searchByBloodGroup(Scanner scanner) {
        System.out.print("Enter Blood Group to search: ");
        String group = scanner.nextLine().trim().toUpperCase();
        boolean found = false;
        System.out.println("\n--- Matching Donors (" + group + ") ---");
        for (Donor d : donors) {
            if (d.getBloodGroup().equals(group)) {
                System.out.println(d);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No donors found for blood group: " + group);
        }
        System.out.println();
    }
    private static void viewBloodStock() {
        System.out.println("\n--- Current Blood Stock (Units) ---");
        for (Map.Entry<String, Integer> entry : bloodStock.entrySet()) {
            System.out.printf("Blood Group %-4s : %2d unit(s)%n", entry.getKey(), entry.getValue());
        }
        System.out.println();
    }

    private static void donateBlood(Scanner scanner) {
        System.out.print("Enter Blood Group donated: ");
        String group = scanner.nextLine().trim().toUpperCase();

        if (!bloodStock.containsKey(group)) {
            System.out.println("Invalid blood group!\n");
            return;
        }
        System.out.print("Enter number of units donated: ");
        int units = scanner.nextInt();
        scanner.nextLine();
        if (units <= 0) {
            System.out.println("Units must be greater than 0.\n");
            return;
        }

        bloodStock.put(group, bloodStock.get(group) + units);
        System.out.println("Thank you! Added " + units + " unit(s) of " + group + ". New Stock: " + bloodStock.get(group) + "\n");
    }

    private static void requestBlood(Scanner scanner) {
        System.out.print("Enter required Blood Group: ");
        String group = scanner.nextLine().trim().toUpperCase();

        if (!bloodStock.containsKey(group)) {
            System.out.println("Invalid blood group!\n");
            return;
        }
        System.out.print("Enter number of units required: ");
        int units = scanner.nextInt();
        scanner.nextLine();
        if (units <= 0) {
            System.out.println("Units must be greater than 0.\n");
            return;
        }

        int available = bloodStock.get(group);
        if (units <= available) {
            bloodStock.put(group, available - units);
            System.out.println("Request approved! Issued " + units + " unit(s) of " + group + ". Remaining Stock: " + bloodStock.get(group) + "\n");
        } else {
            System.out.println("Insufficient stock for " + group + ". Available: " + available + " unit(s).\n");
        }
    }
}