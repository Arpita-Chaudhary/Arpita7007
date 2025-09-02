//[6] Write a program to check whether a number is positive, negative, or zero:
public class CheckNumber {
    public static void main(String[] args) {
        int num = -3; 

        if (num > 0) {
            System.out.println(num + " is positive.");
        } else if (num < 0) {
            System.out.println(num + " is negative.");
        } else {
            System.out.println("The number is zero.");
        }
    }
}
