
//### Question 1: Online Shopping Cart Management (List)
//
//A shopping application needs to manage products selected by customers. Since customers may add the
//same product multiple times, use an ⁠ ArrayList ⁠ to store product names.
//
//Write a Java program to perform the following operations:
//
//•⁠  ⁠Add at least 5 products to the shopping cart.
//
//•⁠  ⁠Display all products in the cart.
//
//•⁠  ⁠Allow the customer to add a new product.
//
//•⁠  ⁠Remove a product from the cart by its name.
//
//•⁠  ⁠Search whether a particular product exists in the cart.
//
//•⁠  ⁠Display the total number of products in the cart.


package javacollection;

import java.util.ArrayList;
import java.util.Scanner;

public class Q11OnlineShop {
    public static void main(String[] args) {
        ArrayList<String> cart = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // 1. Add at least 5 products to the shopping cart
        cart.add("Laptop");
        cart.add("Mouse");
        cart.add("Keyboard");
        cart.add("Headphones");
        cart.add("Mouse"); // Duplicate product allowed in ArrayList

        // 2. Display all products in the cart
        System.out.println("Initial Shopping Cart: " + cart);

        // 3. Allow the customer to add a new product
        System.out.print("\nEnter a new product to add: ");
        String newProduct = scanner.nextLine();
        cart.add(newProduct);
        System.out.println("Updated Cart: " + cart);

        // 4. Remove a product from the cart by its name
        System.out.print("\nEnter a product name to remove: ");
        String removeProduct = scanner.nextLine();
        if (cart.remove(removeProduct)) {
            System.out.println("'" + removeProduct + "' removed from the cart.");
        } else {
            System.out.println("'" + removeProduct + "' was not found in the cart.");
        }

        // 5. Search whether a particular product exists in the cart
        System.out.print("\nEnter a product name to search: ");
        String searchProduct = scanner.nextLine();
        if (cart.contains(searchProduct)) {
            System.out.println("'" + searchProduct + "' is in the shopping cart.");
        } else {
            System.out.println("'" + searchProduct + "' is NOT in the shopping cart.");
        }

        // 6. Display the total number of products in the cart
        System.out.println("\nFinal Shopping Cart: " + cart);
        System.out.println("Total number of products in the cart: " + cart.size());

        scanner.close();
    }
}

