package Arrays;

import java.util.Scanner;

public class MinimumElementInArray {
    static void main(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array");
        int arraySize = sc.nextInt();
        int array[] = new int[arraySize];

        System.out.println("Enter the value at each index of the array");
        for (int i = 0; i < arraySize; i++) {
            array[i] = sc.nextInt();
        }

        // minimum (same as maximum, bas sign change karenge)
        int min = array[0];
        for (int i = 0; i < arraySize; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }

        System.out.println("Minimum element in the array = " + min);
    }
    }
