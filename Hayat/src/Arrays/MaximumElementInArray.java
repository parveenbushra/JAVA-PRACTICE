package Arrays;

import java.util.Scanner;

public class MaximumElementInArray {
    static void main(){
        /**
         * TODO
         * Hum isliye likhte hain (array[i] > max) kyunki hume dekhna hota hai naya number purane se bada hai ya nahi.
         */
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array");
        int arraySize = sc.nextInt();
        int array[] = new int[arraySize];

        System.out.println("Enter the value at each index of the array");
        for (int i = 0; i < arraySize; i++) {
            array[i] = sc.nextInt();
        }

        // maximum nikalne ke liye
        int max =Integer.MAX_VALUE;
        System.out.println(max);
//        int max = array[0];
        for (int i = 0; i < arraySize; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }

        System.out.println("Maximum element in the array = " + max);

    }
}
