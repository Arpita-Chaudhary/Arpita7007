// [9] Write a program to demonstrate autoboxing and unboxing:

public class AutoUnboxing {
    public static void main(String[] args) {
        // Autoboxing: converting primitive int to Integer object automatically
        int num = 100;
        Integer obj = num;  // Autoboxing
        System.out.println("Autoboxing : int to Integer -> " + obj);

        // Unboxing: converting Integer object back to primitive int automatically
        Integer obj2 = 200;
        int num2 = obj2;    // Unboxing
        System.out.println("Unboxing : Integer to int -> " + num2);
    }
}
