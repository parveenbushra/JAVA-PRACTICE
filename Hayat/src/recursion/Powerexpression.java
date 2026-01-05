package recursion;
// Find, X^A * Y^B
import java.util.Scanner;

public class Powerexpression {

    public static int power(int num, int pow) {
        if (pow == 0) {
            return 1;
        }
        return num * power(num, pow - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter X: ");
        int x = sc.nextInt();

        System.out.print("Enter A: ");
        int a = sc.nextInt();

        System.out.print("Enter Y: ");
        int y = sc.nextInt();

        System.out.print("Enter B: ");
        int b = sc.nextInt();

        int result = power(x, a) * power(y, b);

        System.out.println("Result = " + result);
    }
}

