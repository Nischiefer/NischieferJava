package javacollection;
//Question 1: List – Student Marks Management
//
//Write a Java program to manage student marks using an ⁠ ArrayList ⁠.
//
//Your program should:
//
//•⁠  ⁠Create an ⁠ ArrayList ⁠ to store marks of 10 students.
//
//•⁠  ⁠Insert marks entered by the user.
//
//•⁠  ⁠Display all student marks.
//
//•⁠  ⁠Find and display the highest and lowest marks.
//
//•⁠  ⁠Calculate and display the average marks.
//
//•⁠  ⁠Search for a particular mark in the list.
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Q1ArrayListStu {
public static void main(String[] args) {
	
	List<Double> lst = new ArrayList<>();
	
	Scanner sc = new Scanner(System.in);
	
	//1
	System.out.println("Enter 10 Student's marks: ");
	for(int i = 0; i<10; i++) {
		System.out.println("Student "+ (i+1) + ": ");
		lst.add(sc.nextDouble());
	}
	
	//2
	System.out.println("\nAll Student Marks: " + lst);
	
	//3
	double highest = Collections.max(lst);
	double lowest = Collections.min(lst);
	
	System.out.println("\nHighest Marks: " + highest);
	System.out.println("\nLowest Marks: " + lowest);
	
	//4
	double sum =0;
	for(double m: lst) {
		sum += m;
	}
	System.out.println("\nAverage Marks = " + (sum/lst.size()));
	
	//5
	System.out.println("\nEnter a Marks to Search: ");
	double ms = sc.nextDouble();
	
	if(lst.contains(ms)) {
		int pos = lst.indexOf(ms)+1;
		System.out.println("The Marks "+ ms+ " is in " + pos + " position.");
	}
	else {
		System.out.println("The Marks " + ms+ " was not found in the list");
	}
	
	
	sc.close();
	}
}
