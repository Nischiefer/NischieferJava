//Question 3: Map – Student Information Management
//
//Write a Java program to manage student information using a ⁠ HashMap ⁠.
//
//Your program should:
//
//•⁠  ⁠Create a ⁠ HashMap ⁠ to store student ID as the key and student name as the value.
//
//•⁠  ⁠Insert information of at least five students.
//
//•⁠  ⁠Display all student IDs and names using ⁠ entrySet() ⁠.
//
//•⁠  ⁠Search for a student using their ID.
//
//•⁠  ⁠Update the name of an existing student.
//
//•⁠  ⁠Remove a student using their ID.
//
//•⁠  ⁠Display the total number of students.

package javacollection;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Q3StudentInfo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<Integer, String> students = new HashMap<>();

        // 1. Insert information of at least five students (Key: Student ID, Value: Name)
        students.put(101, "Aarav Sharma");
        students.put(102, "Sita Thapa");
        students.put(103, "Rohan Gurung");
        students.put(104, "Priya Karki");
        students.put(105, "Nabin Adhikari");

        // 2. Display all student IDs and names using entrySet()
        System.out.println("=== All Students ===");
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " | Name: " + entry.getValue());
        }

        // 3. Search for a student using their ID
        System.out.print("\nEnter Student ID to search: ");
        int searchId = scanner.nextInt();
        if (students.containsKey(searchId)) {
            System.out.println("Found -> ID: " + searchId + " | Name: " + students.get(searchId));
        } else {
            System.out.println("Student with ID " + searchId + " not found.");
        }

        // 4. Update the name of an existing student
        System.out.print("\nEnter Student ID to update name: ");
        int updateId = scanner.nextInt();
        scanner.nextLine(); // Consume leftover newline
        if (students.containsKey(updateId)) {
            System.out.print("Enter new name: ");
            String newName = scanner.nextLine();
            students.put(updateId, newName); // Overwrites the existing value for updateId
            System.out.println("Updated -> ID: " + updateId + " | Name: " + students.get(updateId));
        } else {
            System.out.println("Cannot update: Student ID " + updateId + " does not exist.");
        }

        // 5. Remove a student using their ID
        System.out.print("\nEnter Student ID to remove: ");
        int removeId = scanner.nextInt();
        String removedStudent = students.remove(removeId);
        if (removedStudent != null) {
            System.out.println("Removed student: " + removedStudent + " (ID: " + removeId + ")");
        } else {
            System.out.println("Student with ID " + removeId + " was not found.");
        }

        // 6. Display updated records and total number of students
        System.out.println("\n=== Updated Student Records ===");
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " | Name: " + entry.getValue());
        }
        System.out.println("Total number of students: " + students.size());

        scanner.close();
    }
}
