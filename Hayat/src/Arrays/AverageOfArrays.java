package Arrays;

import java.util.Scanner;

public class AverageOfArrays {
    static void main(){
        /**
         * TODO
         * Pehle array ke elements ka sum nikalo
         * Total sum ko number of elements se divide karo
         * Division ke liye double data type use karo
         * but sum or n dono hi int type hai or int mei decimal nahi show hoga
         *Result ko average nikalo
         */
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int arraySize = sc.nextInt();
        int array[] = new int[arraySize];

        System.out.println("Enter the value at each index of the array");
        for (int i = 0; i < arraySize; i++) {
            array[i] = sc.nextInt();
            int sum = array[i];
        }
        // sum ke liye
        int sum = 0;
//        for (int i = 0; i < arraySize; i++) {
//            sum = sum + array[i];
//        }
        // averge ke liye
        double average = (double) sum / arraySize;
        System.out.println("Sum of array elements = " + sum);
        System.out.println("Average of array elements = " + average);
    }
        }