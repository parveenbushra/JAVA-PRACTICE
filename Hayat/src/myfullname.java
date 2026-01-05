import java.util.Scanner;

public class myfullname {
    static void main() {
        System.out.println("first name");
        String myfullname;
        Scanner sc = new Scanner(System.in);
        myfullname = sc.nextLine();
        System.out.println("last name");
        String lastname;
        lastname = sc.nextLine();
        System.out.println("fullname " + myfullname+" "+ lastname);
    }
}
