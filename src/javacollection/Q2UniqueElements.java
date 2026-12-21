//Question 2: Set – Unique Elements Management
//
//Write a Java program to manage a collection of numbers using a ⁠ HashSet ⁠.
//
//Your program should:
//
//•⁠  ⁠Create a ⁠ HashSet ⁠ to store integer numbers.
//
//•⁠  ⁠Insert 10 numbers entered by the user.
//
//•⁠  ⁠Display all unique numbers.
//
//•⁠  ⁠Check whether a particular number exists in the set.
//
//•⁠  ⁠Remove a specified number from the set.
//
//•⁠  ⁠Display the total number of unique elements.

package javacollection;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Q2UniqueElements {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Set<Integer> numbers = new HashSet<>();

        // 1. Insert 10 numbers entered by the user
        System.out.println("Enter 10 integer numbers (duplicates will be ignored automatically):");
        for (int i = 1; i <= 10; i++) {
            System.out.print("Number " + i + ": ");
            int num = scanner.nextInt();
            numbers.add(num);
        }

        // 2. Display all unique numbers
        System.out.println("\nUnique numbers in the set: " + numbers);

        // 3. Check whether a particular number exists in the set
        System.out.print("\nEnter a number to search: ");
        int searchNum = scanner.nextInt();
        if (numbers.contains(searchNum)) {
            System.out.println(searchNum + " exists in the set.");
        } else {
            System.out.println(searchNum + " does not exist in the set.");
        }

        // 4. Remove a specified number from the set
        System.out.print("\nEnter a number to remove: ");
        int removeNum = scanner.nextInt();
        if (numbers.remove(removeNum)) {
            System.out.println(removeNum + " has been removed from the set.");
        } else {
            System.out.println(removeNum + " was not found in the set.");
        }

        // 5. Display updated set and total number of unique elements
        System.out.println("\nUpdated unique numbers: " + numbers);
        System.out.println("Total number of unique elements: " + numbers.size());

        scanner.close();
    }
}
