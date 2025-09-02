// [18] Write a program to demonstrate numeric overflow in Java:

public class NumericOverflow {
    public static void main(String[] args) {
        // Maximum value an int can hold in Java
        int max = Integer.MAX_VALUE;

        System.out.println("Max int value : " + max);

        // Adding 1 causes overflow
        int overflow = max + 1;

        System.out.println("After adding 1 (overflow) : " + overflow);
    }
}
`