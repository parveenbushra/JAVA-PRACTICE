package Arrays;

import java.util.Scanner;
import java.util.function.ToDoubleBiFunction;

public class SumAllEementsInArrays {
    static void main(){
       /**
        * TODO:
//        * find the sum of all elements in array
        */
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int arraySize = sc.nextInt();
        int array[] = new int[arraySize];

        System.out.println("Enter the value at each index of the array");
        for (int i = 0; i < arraySize; i++) {
            array[i] = sc.nextInt();
        }
        System.out.println("Value of the array is : ");
        for (int j = 0; j < arraySize; j++) {
            System.out.println(array[j]);
        }
        // sum ke liye
        int sum = 0;
        for (int k = 0; k < arraySize; k++) {
            sum = sum + array[k];
        }
        System.out.println("Sum of all elements in array = " + sum);
    }
}