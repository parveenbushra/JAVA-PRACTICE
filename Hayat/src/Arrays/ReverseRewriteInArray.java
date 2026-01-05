package Arrays;

import java.util.Scanner;

public class ReverseRewriteInArray {
    static void main(){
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
        int newArray[] = new int[arraySize];
        for(int i = 0; i < arraySize; i++) {
            newArray[i] = array[i];
        }

        // Second array ko reverse mei print karne ke liye
        System.out.println("Second array in reverse order : ");
        for (int i = arraySize - 1; i >= 0; i--) {
            System.out.println(newArray[i]);
        }
    }
}
