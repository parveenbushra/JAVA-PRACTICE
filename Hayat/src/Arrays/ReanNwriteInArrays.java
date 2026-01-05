package Arrays;

import java.util.Scanner;

public class ReanNwriteInArrays {
    static void main() {
        /**
         * TODO:
         * 1 declare array size (hardcoded or user input)
         * 2 make a loop of array size
         * 3 take input of each index in loop
         * 4 create another loop of array size
         * 5 print each index value in that loop
          */
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int arraySize = sc.nextInt();
        int array[]  = new int [arraySize];

        System.out.println("Enter the value at each index of the array");
        for(int i = 0 ; i<arraySize; i++){
            array[i] = sc.nextInt();
        }

        System.out.println("Value of the array is : ");
        for(int j = 0 ; j<arraySize ; j++){
            System.out.println(array[j]);
        }





    }
}
