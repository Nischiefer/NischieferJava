//### Question 22: Online Examination System (Set)
//
//An online examination system needs to maintain a list of students who have submitted 
//their examination answers. Each student should be counted only once, even if they submit multiple times.
//
//Write a Java program using ⁠ HashSet ⁠ to perform the following operations:
//
//•⁠  ⁠Add student IDs of at least 10 students who submitted their answers.
//
//•⁠  ⁠Avoid duplicate student IDs automatically.
//
//•⁠  ⁠Display all submitted student IDs.
//
//•⁠  ⁠Check whether a particular student has submitted the examination.
//
//•⁠  ⁠Remove a student ID if the submission is invalid.
//
//•⁠  ⁠Display the total number of unique students who submitted their answers.
package javacollection;

import java.util.HashSet;
import java.util.Scanner;

public class Q22OnlineExamination {
	public static void main(String[] args) {
		HashSet<String> subStd = new HashSet<>();
		Scanner sc = new Scanner(System.in);
		
		//1.Add student
		subStd.add("STU101");
		subStd.add("STU102");
		subStd.add("STU103");
		subStd.add("STU104");
		subStd.add("STU105");
		subStd.add("STU106");
		subStd.add("STU107");
		subStd.add("STU108");
		subStd.add("STU109");
		subStd.add("STU110");
		
		//2.Avoid dublicate Std ids
		subStd.add("STU101");
		subStd.add("STU105");
		
		//3.Display all Submitted Student ID
		
		System.out.println("Submitted Student Ids: "+ subStd);
		
		//4.Check whether a particular Student submitted THE exaM
		System.out.println("Enter a Student ID to check for exam:");
		String chkstd = sc.next();
		
		if(subStd.contains(chkstd)) {
			System.out.println("Yes!! Student: "+ chkstd + " has submitted the exam!!");
		}else {
			
			System.out.println("Nope!! Student: "+ chkstd + " has NOT submitted the exam!!");
		}
		
		//5.remove stduentid if submission is invalid
		System.out.println("\n Enter an invalid Student Id to remove: ");
		String invalidstd = sc.next();
		
		if(subStd.remove(invalidstd)) {
			System.out.println("Student "+ invalidstd+ " has been removed!!");
		}else {
			
			System.out.println("Student "+ invalidstd+ " NOT FOUND!!");
		}
		
		//6. Display the total number of student 
		System.out.println("\nUpdated Submitted Student IDs:  "+ subStd);
		System.out.println("\nTotal Unique Students who Submitted:  "+ subStd.size());
		sc.close();
		
		
	}
}
