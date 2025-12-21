package Datatype;

public class DataTypeDemo {

	    // primitive data types
	    byte b = 10;
	    short s = 200;
	    int i = 5000;
	    long l = 123456789L;
	    float f = 12.34f;
	    double d = 45.6789;
	    char c = 'A';
	    boolean flag = true;

	    // non-primitive data types
	    String str = "Harish";
	    int[] arr = {1, 2, 3, 4, 5};

	    // -------- Instance Methods (object required) --------
	    public void showPrimitives() {
	        System.out.println("Byte: " + b);
	        System.out.println("Int: " + i);
	        System.out.println("Double: " + d);
	    }

	    public void showNonPrimitives() {
	        System.out.println("String: " + str);
	        System.out.println("Array element: " + arr[2]);
	    }

	    public void displayMessage() {
	        System.out.println("This is an instance method");
	    }

	    // -------- Static Methods (no object required) --------
	    public static void calculateSum(int a, int b) {
	        System.out.println("Sum = " + (a + b));
	    }

	    public static void showStaticMessage() {
	        System.out.println("This is a static method");
	    }

	    public static int multiply(int x, int y) {
	        return x * y;
	    }

	    // -------- Main Method --------
	    public static void main(String[] args) {
	        // create object to call instance methods
	        DataTypeDemo obj = new DataTypeDemo();

	        // call instance methods
	        obj.showPrimitives();
	        obj.showNonPrimitives();
	        obj.displayMessage();

	        // call static methods
	        DataTypeDemo.calculateSum(10, 20);
	        DataTypeDemo.showStaticMessage();
	        System.out.println("Multiplication = " + DataTypeDemo.multiply(5, 4));
	    }
	}

	