package recursion;

import java.util.Scanner;

public class FibonacciNth {

        // Recursive function
        static int fibonacci(int n) {

            // Base case
            if (n == 0) {
                return 0;
            }
            if (n == 1) {
                return 1;
            }

            // Recursive call
            return fibonacci(n - 1) + fibonacci(n - 2);
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter n: ");
            int n = sc.nextInt();

            int result = fibonacci(n);

            System.out.println("Nth Fibonacci number is: " + result);
        }
    }



