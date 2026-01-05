import java.util.Scanner;

public class Sanem {
    static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
   //    System.out.println("Enter how many time you want loop");
//        int max = scanner.nextInt();
//
//
//        for (int i = 0; i < max; i++) {
//            System.out.println(i);
//        }
// ############
//    System.out.print("Enter your letter: ");
//    char alpha = sc.next().toLowerCase().charAt(0);
//    switch(alpha){
//        case 'a':
//        case 'e':
//        case 'i':
//        case 'o':
//        case 'u':
//            System.out.println("vowel");
//            break;
//        default:
//            System.out.println("Consonent");
//#####################
//    }
//        System.out.println("Enter your n value");
//        int n = sc.nextInt();
//        int sum = 0;
//        for(int i = 1; i<= n; i++){
//            sum = sum + i;
//        }
//        System.out.println("natural number " + sum );
//    ######################
    int num;
    System.out.println("Enter your number: ");
    num = sc.nextInt();
    int org= num;
    int sum=0;
        while(num>0){
            int digit = num % 10;
            int power = digit*digit*digit;
            sum = sum +power;
            num = num/10;
        }
        if(sum == org)
            System.out.println("This number is an Armstrong number. ");
        else
            System.out.println("This number is Not Armstrong Number");
    }
}
