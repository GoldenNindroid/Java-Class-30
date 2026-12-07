package codingal.SecondSetOfClasses.ClassThirty;

import java.util.Scanner;

public class project {
    static void bubbleSort(int arr[], int n){
        int i,j,temp;
        boolean swapped;
   
        for (i = 0; i < n-1; i++) {
            swapped = false;
            for (j = 0; j < n-i-1; j++) {
                if (arr[j] > arr[j+1]){
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swapped = true;
                }
            }
            if(!swapped) break;
        }
    }

    static int[] mergeArray(int arr1[], int arr2[]){
        int n1 = arr1.length;
        int n2 = arr2.length;
        int[] mergearr = new int[n1 + n2];
        
        int i = 0, j = 0, k = 0;
        while (i < n1 && j < n2) {
            if (arr1[i] <= arr2[j]) {
                mergearr[k++] = arr1[i++];
            } else {
                mergearr[k++] = arr2[j++];
            }
        }
        while (i < n1) {
            mergearr[k++] = arr1[i++];
        }
        while (j < n2) {
            mergearr[k++] = arr2[j++];
        }
        return mergearr;
    }

    static void printArray(int arr[]){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + ", ");
        }
        System.out.println();
    }
       public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.println("Number of elements of Array 1: ");
        int n1 = scn.nextInt();

        int[] arr1 = new int[n1];

        System.out.println("Enter the elements");
        for (int i = 0; i < n1; i++) {
            arr1[i] = scn.nextInt();
        }

        System.out.println("Array 1: ");
        printArray(arr1);
        bubbleSort(arr1, n1);
        System.out.println("Sorted Array 1: ");
        printArray(arr1);
        //Array 2
        System.out.println("Number of elements of Array 2: ");
        int n2 = scn.nextInt();

        int[] arr2 = new int[n2];

        System.out.println("Enter the elements");
        for (int i = 0; i < n2; i++) {
            arr2[i] = scn.nextInt();
        }

        System.out.println("Array 2: ");
        printArray(arr2);
        bubbleSort(arr2, n2);
        System.out.println("Sorted Array 2: ");
        printArray(arr2);

        //merge
        int[] arr3 = mergeArray(arr1, arr2);
        System.out.println("Merged Array:");
        printArray(arr3);

        scn.close();
    }
}
