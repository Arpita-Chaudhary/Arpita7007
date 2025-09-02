// [13] Write a program to show the difference between static and instance variables:

public class Variables {
    // Instance variable: Each object has its own copy
    int instanceVar = 10;

    // Static variable: Shared by all objects of the class
    static int staticVar = 20;

    public void showValues(String objectName) {
        System.out.println(objectName + " - instanceVar: " + instanceVar + ", staticVar: " + staticVar);
    }

    public static void main(String[] args) {
        // Creating first object
       Variables obj1 = new Variables();
        obj1.instanceVar = 50;  // changing instance variable
        Variables.staticVar = 100;  // changing static variable

        // Creating second object
        Variables obj2 = new Variables();
        obj2.instanceVar = 250;

        // Display values
        obj1.showValues("Object 1");
        obj2.showValues("Object 2");
    }
}
