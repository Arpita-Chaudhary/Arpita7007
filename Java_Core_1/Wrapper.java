// [14]  Write a program to use wrapper class methods to convert numbers to binary and hexadecimal:

public class Wrapper {
    public static void main(String[] args) {
        int number = 47;  

        // Using Integer wrapper class methods
        String binary = Integer.toBinaryString(number);
        String hexadecimal = Integer.toHexString(number);

        System.out.println("Number : " + number);
        System.out.println("Binary : " + binary);
        System.out.println("Hexadecimal : " + hexadecimal);
    }
}

