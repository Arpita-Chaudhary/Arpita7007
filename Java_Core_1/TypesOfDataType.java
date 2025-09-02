// [15]  Write a program to show memory allocation difference between primitive and reference variables:

public class TypesOfDataType {
    public static void main(String[] args) {
        // Primitive variable (stores actual value)
        int a = 10;
        int b = a; // b gets a copy of a's value

        b = 20; // changing b doesn't affect a

        System.out.println("Primitive Types :");
        System.out.println("a : " + a); // 10
        System.out.println("b : " + b); // 20

        // Reference variable (stores reference to an object)
        int[] array1 = {1, 2, 3};
        int[] array2 = array1; // both point to the same array in memory

        array2[0] = 55; // changing array2 also changes array1

        System.out.println("\nReference Types:");
        System.out.println("array1[0] : " + array1[0]); 
        System.out.println("array2[0] : " + array2[0]); 
    }
}
