// [4]  Write a program to swap two numbers without using a third variable:

public class SwapUsingThirdVariable {
    public static void main(String[] args) {
        int a = 25;
        int b = 50;
        
        System.out.println("Before swap:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // Swapping using third variable
        int temp = a;
        a = b;
        b = temp;

        System.out.println("After swap:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
