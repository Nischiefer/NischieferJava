package interface_Practice;
//7. Write a Java program to create an interface Sortable with a method sort() that sorts an array of integers 
//in ascending order. Create two classes BubbleSort and SelectionSort that implement the Sortable interface and provide 
//their own implementations of the sort() method.


import java.util.Arrays;
import java.util.Scanner;

interface Sortable {
    void sort(int[] arr);
}

class BubbleSort implements Sortable {
    @Override
    public void sort(int[] arr) {
        int n = arr.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }
}

class SelectionSort implements Sortable {
    @Override
    public void sort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }
}

public class Q7Sorting {
    public static void main(String[] args) {
        int[] num = new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 5 numbers: ");

        for (int i = 0; i < 5; i++) {
            num[i] = sc.nextInt();
        }

        // Clone the input array so both algorithms sort the original unsorted values
        int[] arr1 = num.clone();
        Sortable bubble = new BubbleSort();
        bubble.sort(arr1);
        System.out.println("Bubble Sort:    " + Arrays.toString(arr1));

        int[] arr2 = num.clone();
        Sortable selection = new SelectionSort();
        selection.sort(arr2);
        System.out.println("Selection Sort: " + Arrays.toString(arr2));

        sc.close();
    }
}