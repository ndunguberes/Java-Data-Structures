package Operators;

public class AssignmentOperators {
    public static void main(String[] args) {

        int x = 5;
        int y = 7;
        int z = 12;
        int w = 20;
        int v = 33;

        x += 10; //x = x+10 Sum Assignment
        y -= 2; //y = y-2 Difference Assignment
        z *= 2; //z = z*2 Product Assignment
        w /= 4; //w = w/4 Quotient Assignment
        v %= 2; //v = v%2 Modulus Assignment


        //Outputs

        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println(w);
        System.out.println(v);
    }
}
