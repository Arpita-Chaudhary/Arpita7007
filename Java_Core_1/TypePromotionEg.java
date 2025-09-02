// [12]  Write a program to demonstrate type promotion in arithmetic operations:

public class TypePromotionEg {
    public static void main(String[] args) {
        byte a = 15;
        byte b = 30;

        // a + b promotes both bytes to int automatically
        int sum = a + b;

        System.out.println("byte a : " + a);
        System.out.println("byte b : " + b);
        System.out.println("Sum promoted to int : " + sum);

        // Mixing int and double 
        int i = 7;
        double d = 5.5;
        double result = i + d;

        System.out.println("int i : " + i);
        System.out.println("double d : " + d);
        System.out.println("Result promoted to double : " + result);
    }
}