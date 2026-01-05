import java.util.Scanner;

public class Chopstick
{
    public void fullname(){
        System.out.print("My first name ");
        String fn = new String();
        Scanner sc = new Scanner(System.in);
        fn = sc.nextLine();
        System.out.print("My middle name ");
        String mn = new String();
        mn = sc.nextLine();
        System.out.print("My last name ");
        String ln = new String();
        ln = sc.nextLine();
        System.out.print("My complete name is ");
        String jholachap = fn+" " + mn+" " + ln+" " ;
        System.out.print(jholachap);

    }
}
