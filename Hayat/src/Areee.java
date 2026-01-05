import java.util.Scanner;

public class Areee {

    public void sumofnumbers() {
        int i, sum = 0;

        int[] inputarray = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19};
        for (i = 0; i < 9; i++)
        {
            sum += inputarray[i];
        }
        System.out.println(sum);
    }

    public void sumofnumbersFromUserInput() {
        int i, sum = 0;

        int[] inputarray = new int[10];

        //
        for (i = 0; i <= 9; i++)
        {
            System.out.println("Enter value of index "+i);
            Scanner sc = new Scanner(System.in);
            inputarray[i] = sc.nextInt();
        }

        // print the values of array
        int j = 0;
        while(j < 10){
            System.out.printf(inputarray[j++]+",");
        }
//        System.out.println("value of at index is "+sum);

    }


}