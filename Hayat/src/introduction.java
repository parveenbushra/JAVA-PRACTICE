import java.util.Scanner;

public class introduction {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("What's your name?");
        String name = sc.nextLine();

        System.out.println("How old are you?");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Which city are you from?");
        String city = sc.nextLine();

        System.out.println("My Introduction:");
        System.out.println("Hello, my name is " + name + ". I am " + age + " years old and I live in " + city + ".");
    }
}

