package Searching;

public class LinearSearch {
    static void main(){
        int[] aree = {7,4,0,-14,3,9,8,2,11,10};
        int n = 5;   // number change kar ke dekhenge

        int i;
        for (i = 0; i < aree.length; i++) {
            if (aree[i] == n)
            {
                System.out.println("found");
                return;   // mil gaya tho yahin ruk jao
            }
        }
        System.out.println("not found");
        }
    }

