// [7] Write a program to print default values of instance variables in a class:

public class DefaultValuesProg {
    // Instance variables (not initialized)
    byte b;
    short s;
    int i;
    long l;
    float f;
    double d;
    char c;
    boolean bool;
    String str;

    public void printDefaults() {
        System.out.println("Default byte: " + b);
        System.out.println("Default short: " + s);
        System.out.println("Default int: " + i);
        System.out.println("Default long: " + l);
        System.out.println("Default float: " + f);
        System.out.println("Default double: " + d);
        System.out.println("Default char: [" + c + "]");
        System.out.println("Default boolean: " + bool);
        System.out.println("Default String: " + str);
    }

    public static void main(String[] args) {
        DefaultValuesProg obj = new DefaultValuesProg();
        obj.printDefaults();
    }
}
