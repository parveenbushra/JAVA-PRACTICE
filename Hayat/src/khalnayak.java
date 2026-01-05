public class khalnayak {
    static void main() {
        int a, i;
        i = 1;
        a = 3;
        System.out.println("Table of 3");
        while (i <= 10) {
            System.out.print(a);
            System.out.print("*");
            System.out.print(i);
            System.out.print("=");
            System.out.print(a * i);
            System.out.println();
            i++;
        }
    }
}
