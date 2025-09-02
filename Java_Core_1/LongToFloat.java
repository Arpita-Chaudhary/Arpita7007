// [19] Write a program to check if a long value can be stored in a float variable and display the result:

public class LongToFloat{
    public static void main(String[] args) {
        long longValue = 123456789012345L; // a large long value

        // Convert long to float
        float floatValue = longValue;

        // Convert float back to long
        long convertedBack = (long) floatValue;

        // Print original and converted values
        System.out.println("Original long value : " + longValue);
        System.out.println("Converted to float : " + floatValue);
        System.out.println("Converted back to long : " + convertedBack);

        // Check if value is preserved
        if (longValue == convertedBack) {
            System.out.println("The long value fits in a float without loss.");
        } else {
            System.out.println("The long value does not fit in a float accurately.");
        }
    }
}
