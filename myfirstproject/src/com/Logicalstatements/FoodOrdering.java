package com.Logicalstatements;
import java.util.Scanner;

public class FoodOrdering {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Pizza - 200");
        System.out.println("2. Burger - 120");
        System.out.println("3. Biryani - 180");
        System.out.println("4. Noodles - 100");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        int price = 100;
        String item = "Burger";

        switch (choice) {
            case 1:
                item = "Pizza";
                price = 200;
                break;

            case 2:
                item = "Burger";
                price = 120;
                break;

            case 3:
                item = "Biryani";
                price = 180;
                break;

            case 4:
                item = "Noodles";
                price = 100;
                break;

            
        }

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        int total = price * quantity;

        System.out.println("Item: " + item);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Bill: " + total);

        sc.close();
    }
}

