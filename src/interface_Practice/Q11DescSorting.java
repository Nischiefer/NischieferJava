package interface_Practice;

import java.util.Scanner;

//11. Write a Java program to create an interface Sortable with a method sort (int[] array) that sorts 
//an array of integers in descending order. Create two classes QuickSort and MergeSort that implement the
//Sortable interface and provide their own implementations of the sort() method.

import java.util.Arrays;

public class Q11DescSorting {

    interface Sortable {
        void sort(int[] array);
    }

    private static class QuickSort implements Sortable {
        @Override
        public void sort(int[] array) {
            quickSort(array, 0, array.length - 1);
        }

        private void quickSort(int[] arr, int low, int high) {
            if (low < high) {
                int pivotIndex = partition(arr, low, high);
                quickSort(arr, low, pivotIndex - 1);
                quickSort(arr, pivotIndex + 1, high);
            }
        }

        private int partition(int[] arr, int low, int high) {
            int pivot = arr[high];
            int i = low - 1;

            for (int j = low; j < high; j++) {
                // >= puts larger elements on the left (descending order)
                if (arr[j] >= pivot) {
                    i++;
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }

            int temp = arr[i + 1];
            arr[i + 1] = arr[high];
            arr[high] = temp;
            return i + 1;
        }
    }

    private static class MergeSort implements Sortable {
        @Override
        public void sort(int[] array) {
            if (array.length < 2) {
                return;
            }
            mergeSort(array, 0, array.length - 1);
        }

        private void mergeSort(int[] arr, int left, int right) {
            if (left < right) {
                int mid = left + (right - left) / 2;
                mergeSort(arr, left, mid);
                mergeSort(arr, mid + 1, right);
                merge(arr, left, mid, right);
            }
        }

        private void merge(int[] arr, int left, int mid, int right) {
            int n1 = mid - left + 1;
            int n2 = right - mid;

            int[] leftArr = new int[n1];
            int[] rightArr = new int[n2];

            for (int i = 0; i < n1; i++) leftArr[i] = arr[left + i];
            for (int j = 0; j < n2; j++) rightArr[j] = arr[mid + 1 + j];

            int i = 0, j = 0, k = left;
            while (i < n1 && j < n2) {
                // >= picks the larger value first (descending order)
                if (leftArr[i] >= rightArr[j]) {
                    arr[k++] = leftArr[i++];
                } else {
                    arr[k++] = rightArr[j++];
                }
            }

            while (i < n1) arr[k++] = leftArr[i++];
            while (j < n2) arr[k++] = rightArr[j++];
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] array = new int[5];

        System.out.println("Enter 5 numbers to sort: ");
        for (int i = 0; i < 5; i++) {
            array[i] = sc.nextInt();
        }

        System.out.println("Before Sorting: " + Arrays.toString(array));

        int[] qsArray = array.clone();
        Sortable qs = new QuickSort();
        qs.sort(qsArray);
        System.out.println("QuickSort (Descending): " + Arrays.toString(qsArray));

        int[] msArray = array.clone();
        Sortable ms = new MergeSort();
        ms.sort(msArray);
        System.out.println("MergeSort (Descending): " + Arrays.toString(msArray));

        sc.close();
    }
}
