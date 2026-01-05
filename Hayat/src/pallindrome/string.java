package pallindrome;

import java.util.Scanner;

public class string {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String word = sc.nextLine();

        int start = 0;
        int end = word.length() - 1;

        while (start < end) {

            if (word.charAt(start) == word.charAt(end)){
                start++;
                end--;
            }
         if(start>end)
             System.out.println("this is palindromre");
        }

    }
//
    }
