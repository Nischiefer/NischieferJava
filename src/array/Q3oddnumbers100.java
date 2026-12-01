package array;


//3.WAP to store and print odd numbers from 1 to 100.

public class Q3oddnumbers100 {

	public static void main(String[] args) {
		
		int[] oddNumbers = new int[50];
        int index = 0;

        for (int i = 1; i <= 100; i += 2) {
            oddNumbers[index] = i;
            index++;
        }

        System.out.println("Odd numbers from 1 to 100:");
        for (int num : oddNumbers) {
            System.out.print(num + " ");
		
	}
}
}
