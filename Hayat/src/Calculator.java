//import java.util.Scanner;
//
//public class Calculator {
//    static void main() {
//
//        public void runCalculator();{
//            System.out.println("menu");
//            System.out.println(" 1 addition");
//            System.out.println(" 2 subtraction");
//            System.out.println(" 3 multiply");
//            System.out.println(" 4 divide");
//            System.out.println(" 5 mode");
//            int userSelection;
//
//            switch (userSelection = 0) {
//                case 1:
//                    addition();
//                    break;
//                case 2:
//                    subtraction();
//                    break;
//                case 3:
//                    multiply();
//                    break;
//                case 4:
//                    divide();
//                    break;
//                case 5:
//                    mode();
//                    break;
//                default:
//                    System.out.println("aye boka sahi number dabao");
//            }
//        }
//
//        private static void addition () {
//            int a, b, c;
//            System.out.println("addition");
//            System.out.printf("enter the value of a \n");
//            Scanner sc = new Scanner(System.in);
//            a = sc.nextInt();
//            System.out.printf("enter the value of b \n");
//            b = sc.nextInt();
//            c = a + b;
//            System.out.println("sum of a and b =" + c);
//        }
//
//        private static void subtraction () {
//            int a, b, c;
//            System.out.println("subtraction");
//            System.out.printf("enter the value of a \n");
//            Scanner sc = new Scanner(System.in);
//            a = sc.nextInt();
//            System.out.printf("enter the value of b \n");
//            b = sc.nextInt();
//            c = a - b;
//            System.out.println("sub of a and b =" + c);
//        }
//
//        private static void multiply () {
//            int a, b, c;
//            System.out.println("multipy");
//            System.out.printf("enter the value of a \n");
//            Scanner sc = new Scanner(System.in);
//            a = sc.nextInt();
//            System.out.printf("enter the value of b \n");
//            b = sc.nextInt();
//            c = a * b;
//            System.out.println("mul of a and b =" + c);
//        }
//
//        private static void divide () {
//            int a, b, c;
//            System.out.println("divide");
//            System.out.printf("enter the value of a \n");
//            Scanner sc = new Scanner(System.in);
//            a = sc.nextInt();
//            System.out.printf("enter the value of b \n");
//            b = sc.nextInt();
//            c = a / b;
//            System.out.println("divi of a and b = " + c);
//        }
//
//        private static void mode () {
//            int a, b, c;
//            System.out.println("mode");
//            System.out.printf("enter the value of a \n");
//            Scanner sc = new Scanner(System.in);
//            a = sc.nextInt();
//            System.out.printf("enter the value of b \n");
//            b = sc.nextInt();
//            c = a % b;
//            System.out.println("mode of a and b = " + c);
//        }
//    }
//}