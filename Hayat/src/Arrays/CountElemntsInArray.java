package Arrays;

import java.util.Scanner;

public class CountElemntsInArray {
    static void main(){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array");
        int arraySize = sc.nextInt();
        int array[] = new int[arraySize];

        System.out.println("Enter the value at each index of the array");
        for (int i = 0; i < arraySize; i++) {
            array[i] = sc.nextInt();
        }
        // Positive, negative aur zero numbers ko ginne ke liye teen variables banaye aur unki value 0 rakhi
        int positiveCount = 0;
        int negativeCount = 0;
        int zeroCount = 0;
        // Array ke har number ko ek-ek karke check karega aur dekhega ki wo positive hai, negative hai ya tho zero hai
        for (int i = 0; i < arraySize; i++) {
            if (array[i] > 0) {
                positiveCount++;
            }
            else if (array[i] < 0) {
                negativeCount++;
            }
            else {
                zeroCount++;
            }
        }
        System.out.println("Positive elements = " + positiveCount);
        System.out.println("Negative elements = " + negativeCount);
        System.out.println("Zero elements = " + zeroCount);
    }
}
