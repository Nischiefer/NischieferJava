package array;
//4.WAP to store and print even numbers from 1 to 100.


public class Q4evennumbers {

public static void main(String[] args) {
	int[] evenNumbers = new int[50];
    int index = 0;

    for (int i = 2; i <= 100; i += 2) {
        evenNumbers[index] = i;
        index++;
    }

    System.out.println("Even numbers from 1 to 100:");
    for (int num : evenNumbers) {
        System.out.print(num + " ");
}
}
}