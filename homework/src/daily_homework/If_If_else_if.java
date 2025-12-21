package daily_homework;

public class If_If_else_if {

	public static void main(String[] args) {
		
		// ---------- Using if-else (two numbers) ----------
        int a = 25, b = 50;

        if (a > b) {
            System.out.println(a + " is the largest (if-else)");
        } else {
            System.out.println(b + " is the largest (if-else)");
        }

        if (a < b) {
            System.out.println(a + " is the smallest (if-else)");
        } else {
            System.out.println(b + " is the smallest (if-else)");
        }


        // ---------- Using if-else-if ladder (three numbers) ----------
        int x = 25, y = 50, z = 75;

        if (x > y && x > z) {
            System.out.println(x + " is the largest (if-else-if)");
        } else if (y > x && y > z) {
            System.out.println(y + " is the largest (if-else-if)");
        } else {
            System.out.println(z + " is the largest (if-else-if)");
        }

        if (x < y && x < z) {
            System.out.println(x + " is the smallest (if-else-if)");
        } else if (y < x && y < z) {
            System.out.println(y + " is the smallest (if-else-if)");
        } else {
            System.out.println(z + " is the smallest (if-else-if)");
        }
    }
}

