import java.util.Scanner;

public class Factorial {

    public void runFactorial(){
        // TODO :
        //  1. get number from user to find factorial , say variable name is 'n'.
        //  2. multiply : n * n-1 * n-2 * n-3 * . . . * 1 => use a loop to do multiply.
        //     n= 3 -> 3 * 2 * 1   <=> 1 * 2 * 3
        //  3. print result
        int n,a=1,y=1,r;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        while (a < n)
        {
            a++;
          y=a*y;
        }
        System.out.println("Factorial of "+n+" is "+y);

    }
}
