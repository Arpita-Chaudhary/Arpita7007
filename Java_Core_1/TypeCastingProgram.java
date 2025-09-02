// [8] Write a program to demonstrate implicit and explicit type casting:

public class TypeCastingProgram {
    public static void main(String[] args) {
        // Implicit Casting (smaller to larger type)= done automatically
        int intVal = 10;
        double doubleVal = intVal; // int to double
        System.out.println("Implicit casting (int to double): " + doubleVal);

        // Explicit Casting (larger to smaller type)= done manually
        double d = 5.7;
        int i = (int) d; // double to int
        System.out.println("Explicit casting (double to int): " + i);
    }
}

