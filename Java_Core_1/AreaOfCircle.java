// [10] Write a program to find the area of a circle using a final variable for PI:

public class AreaOfCircle {
    public static void main(String[] args) {
        double PI = 3.14159;
        double radius = 5.0;       
        double area = PI * radius * radius;

        System.out.println("Radius : " + radius);
        System.out.println("Area of the circle : " + area);
    }
}
