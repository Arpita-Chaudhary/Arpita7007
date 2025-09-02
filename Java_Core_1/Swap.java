// [3] Write a program to swap two numbers using a third variable:
public class Swap {
	public static void main(String[]args) {
		
		        int a = 54;
		        int b = 77;

		        System.out.println("Before swapping:");
		        System.out.println("a = " + a);
		        System.out.println("b = " + b);

		        // Swap without third variable
		        a = a + b; 
		        b = a - b; 
		        a = a - b; 

		        System.out.println("After swapping:");
		        System.out.println("a = " + a);
		        System.out.println("b = " + b);
		    }
		}


