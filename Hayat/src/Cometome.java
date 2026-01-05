
import java.util.Scanner;

public class Cometome {
    static void main(){

    int a,b,c;
    Scanner sc = new Scanner( System.in);
        System.out.println("Enter the number of a");
        a = sc.nextInt();

        System.out.println("Enter the number of b");
        b = sc.nextInt();

        System.out.println("Enter the number of c");
        c = sc.nextInt();

if (a>b&a>c)
    System.out.println("a is greater than b & c");
else if (b>a&b>c)
    System.out.println("b is greater than a & c");
else if (c>a&c>b)
    System.out.println("c is greater than a & b");
else
    System.out.println("all are equal");
    }
}
