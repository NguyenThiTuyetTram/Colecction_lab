package org.example;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductManagement pm = new ProductManagement();

        while (true) {
            System.out.println("\n==== Product Management Menu ====");
            System.out.println("1. Add Product");
            System.out.println("2. Retrieve Product by ID");
            System.out.println("3. Update Product Quantity");
            System.out.println("4. Exit");
            System.out.print("Select an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number 1-4.");
                continue;
            }

            switch (choice) {
                case 1: // Add Product
                    try {
                        System.out.print("Enter Product ID: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter Product Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Price: ");
                        double price = Double.parseDouble(scanner.nextLine());

                        System.out.print("Enter Quantity: ");
                        int quantity = Integer.parseInt(scanner.nextLine());

                        Product p = new Product(id, name, price, quantity);
                        pm.addProduct(p);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input format. Please enter numeric values for ID, price, and quantity.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2: // Retrieve Product
                    try {
                        System.out.print("Enter Product ID to retrieve: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        Product p = pm.getProductByID(id);
                        p.displayProductInfo();
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input format. Please enter numeric values.");
                    } catch (ProductNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3: // Update Quantity
                    try {
                        System.out.print("Enter Product ID to update: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter new quantity: ");
                        int quantity = Integer.parseInt(scanner.nextLine());

                        pm.updateProductQuantity(id, quantity);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input format. Please enter numeric values.");
                    } catch (ProductNotFoundException | IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4: // Exit
                    System.out.println("Exiting program");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Enter a number 1-4.");
            }
        }
    }
}
