package Operators;

public class LogicalOperators {
    public static void main(String[] args) {
        int a = 1;
        int b = 2;

        if(a % 2 == 0 && b % 2 == 0) {
            System.out.println("A and B are divisible by 2");
        }else if (a % 2 != 0 || b % 2 != 0) {
            System.out.println("A or B is not divisible by 2");
        }
    }
}
