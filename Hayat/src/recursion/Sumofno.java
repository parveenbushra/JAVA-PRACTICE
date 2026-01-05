package recursion;

import java.util.Scanner;

//sum of natiural numbers
public class Sumofno {
        // Recursive function
        static int sum(int n) {
            if (n == 1) {        // Base case
                return 1;
            } else {
                return n + sum(n - 1);  // Recursive call
            }
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a number: ");
            int n = sc.nextInt();

            int result = sum(n);
            System.out.println("Sum of first " + n + " natural numbers is: " + result);
        }
    }

