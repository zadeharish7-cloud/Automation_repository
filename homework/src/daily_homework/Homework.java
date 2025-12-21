package daily_homework;

public class Homework {

	// ---------- Homework 2: Default values ----------
    // Instance variables
    byte b;
    short s;
    int i;
    long l;
    float f;
    double d;
    char c;
    boolean flag;

    // Non-primitive
    String str;

    // Method to show default values
    public void showDefaults() {
        System.out.println("=== Homework 2: Default Values ===");
        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: [" + c + "]");   // looks blank
        System.out.println("boolean: " + flag);
        System.out.println("String: " + str);
    }

    // ---------- Homework 1: Concatenation ----------
    public void showConcatenation() {
        System.out.println("\n=== Homework 1: Concatenation ===");
        String name = "Harish";
        int age = 28;

        System.out.println("My name is " + name + " and I am " + age + " years old.");

        int number = 100;
        System.out.println("Number concatenation: Value = " + number);

        boolean result = true;
        System.out.println("Boolean concatenation: Result = " + result);

        String city = "Khandala"; // updated city
        System.out.println("I live in " + city + " and my name is " + name + ".");
    }

    // ---------- Main ----------
    public static void main(String[] args) {
        Homework obj = new Homework();

        // Call both homeworks
        obj.showConcatenation();
        obj.showDefaults();
    }
	
}
