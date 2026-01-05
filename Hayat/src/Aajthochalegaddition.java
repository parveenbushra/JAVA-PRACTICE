import java.util.Scanner;
// sum of  all digits of number 4+1+9+7+5 = 26
public class Aajthochalegaddition {
    static void main() {
//        int a, b, c ,d,e,f;
//            System.out.println("addition");
//            System.out.printf("enter the value of a \n");
//            Scanner sc = new Scanner(System.in);
//           a = sc.nextInt();
//           System.out.printf("enter the value of b \n");
//           b = sc.nextInt();
//            System.out.printf("enter the value of c \n");
//           c = sc.nextInt();
//           System.out.printf("enter the value of d \n");
//           d = sc.nextInt();
//           System.out.printf("enter the value of e \n");
//           e = sc.nextInt();
//           f = a + b + c + d + e ;
//           System.out.println("sum of a,b,c,d,e =" + f);

    int a = 41579;
    int sum =0;
    while (a > 0) {
        int digit = a % 10;
        sum = sum + digit;
        a = a / 10;
    }
        System.out.println(sum);
}
}

