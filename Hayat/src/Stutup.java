
import java.sql.SQLOutput;
import java.util.Scanner;

public class Stutup {
    static void main (){
//        int a;
//        a=20;
//        if(a>18)
//        {
//            System.out.println("you are major");
//        }
//        else
//        {
//            System.out.println("you are minor");
//        }
//        #############
//       int a;
//        System.out.println("enter the value of a \n ");
//        Scanner sc = new Scanner(System.in);
//        a = sc.nextInt();
//        if(a>33)
//        {
//            System.out.println("you are pass");
//        }
//        if(a<33)
//        {
//            System.out.println("you are fail");
//        }

//        ################# vaiant/ varialble
        int a,b,c;
        System.out.println("enter the value of a ");
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        System.out.println("enter the value of b ");
        b = sc.nextInt();
        System.out.println("enter the value of c ");
        c = sc.nextInt();
        if(a>b&a>c)
            System.out.println("a is greater than b and c ");
        else if (b>a&b>c)
            System.out.println("b is greater than a and c ");
        else if (c>a&c>b)
            System.out.println("c is greater then a and b ");
        else
            System.out.println("all are equal");





    }
    }

