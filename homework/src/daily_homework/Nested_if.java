package daily_homework;

public class Nested_if {
    public static void main(String[] args) {

        int a = 7;

        if (a < 6) {
            System.out.println("a is less than 6");

            if (a == 7) {
                System.out.println("equals to a");

                if (a >= 6) {
                    System.out.println("greater than equals");
                }
            }
        } else {  // 👈 now this is linked to the first if (a < 6)
            System.out.println("invalid number");
        }
    }
}
