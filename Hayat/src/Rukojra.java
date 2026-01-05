import java.util.Scanner;

public class Rukojra {
    static void main(){
                Scanner sc = new Scanner(System.in);

                System.out.println("Enter any word:");
                String word = sc.nextLine();

                System.out.println("Enter index number:");
                int index = sc.nextInt();

                // Extract character
                char ch = word.charAt(index);
                System.out.println("Character at index " + index + " is: " + ch);

                // Convert to lowercase for easy checking
//                char lower = Character.toLowerCase(ch);

                // Check vowel or consonant
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    System.out.println(ch + " is a Vowel.");
                } else {
                    System.out.println(ch + " is a Consonant.");
                }
            }
}
