public class UnaryOperators {

    public void runUnaryOperators() {
        int variable1 = 1;
        int variable2 = 3;
        System.out.println("variable1 is "+ variable1 +" and variable2 is "+ variable2);
        variable2 = variable2 + 1;
        variable1++;
        System.out.println("variable1 is "+ variable1 +" and variable2 is "+ variable2);
        variable2 = variable2 - 2; // variable2 -= 2;   ye same kaam karega
        ++variable1;
        System.out.println("variable1 is "+ variable1 +" and variable2 is "+ variable2);
        variable2 = ++variable1 + variable2;
        variable1--;
        ++variable1;
        System.out.println("variable1 is "+ variable1 +" and variable2 is "+ variable2);
        variable1 += variable2++;
        variable2--;
        --variable1;
        System.out.println("variable1 is "+ variable1 +" and variable2 is "+ variable2);

    }

    public void runUnaryOperators2() {
        int a = 5;
        int b =7;
        int c = 11;

        int result;
        result = a++ + ++b + --c + b++;
        System.out.println(result);
    }


}
