package static_variable;

public class StaticVariable {
	 // ---------- Static Variables (all datatypes) ----------
    static byte b = 10;
    static short s = 200;
    static int i = 5000;
    static long l = 123456789L;
    static float f = 12.34f;
    static double d = 56.789;
    static char c = 'A';
    static boolean flag = true;

    static String name = "Harish"; // Non-primitive

    // ---------- Instance Method 1 ----------
    public void showNumbers() {
        System.out.println(b);
        System.out.println(s);
        System.out.println(i);
        System.out.println(l);
    }

    // ---------- Instance Method 2 ----------
    public void showOthers() {
        System.out.println(f);
        System.out.println(d);
        System.out.println(c);
        System.out.println(flag);
        System.out.println(name);
    }

    // ---------- Static Method 1 ----------
    public static void displayNumbers() {
        System.out.println(b);
        System.out.println(s);
        System.out.println(i);
        System.out.println(l);
    }

    // ---------- Static Method 2 ----------
    public static void displayOthers() {
        System.out.println(f);
        System.out.println(d);
        System.out.println(c);
        System.out.println(flag);
        System.out.println(name);
    }

    // ---------- Main Method ----------
    public static void main(String[] args) {
        StaticVariable obj = new StaticVariable();

        // Call instance methods
        obj.showNumbers();
        obj.showOthers();

        // Call static methods
        StaticVariable.displayNumbers();
        StaticVariable.displayOthers();
}
}