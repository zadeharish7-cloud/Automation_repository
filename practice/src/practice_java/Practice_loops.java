package practice_java;

public class Practice_loops {
	
public static void main(String[] args) {
	
	
	int n = 5; // height of upper half

    // Upper half
    for (int i = 1; i <= n; i++) {
        // spaces
        for (int j = i; j < n; j++) {
            System.out.print(" ");
        }
        // increasing numbers
        for (int k = 1; k <= i; k++) {
            System.out.print(k);
        }
        // decreasing numbers
        for (int l = i - 1; l >= 1; l--) {
            System.out.print(l);
        }
        System.out.println();
    }

 // Lower half
    for (int i = n - 1; i >= 1; i--) {
        // spaces
        for (int j = n; j > i; j--) {
            System.out.print(" ");
        }
        // increasing numbers
        for (int k = 1; k <= i; k++) {
            System.out.print(k);
        }
        // decreasing numbers
        for (int l = i - 1; l >= 1; l--) {
            System.out.print(l);
        }
        System.out.println();
    }

}
}