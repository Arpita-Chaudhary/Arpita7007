// [17] Write a program to use var (Java 10+) for type inference:

public class TypeInference {
    public static void main(String[] args) {
        // Using var for type inference
        var number = 75;             // inferred as int
        var name = "Java";           // inferred as String
        var price = 17.99;           // inferred as double
        var isActive = true;         // inferred as boolean

        System.out.println("Number : " + number);
        System.out.println("Name : " + name);
        System.out.println("Price : " + price);
        System.out.println("Active : " + isActive);
    }
}


