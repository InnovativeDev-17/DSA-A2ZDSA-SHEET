// Pattern: Square Pattern
// Concept: Nested Loops
// Time Complexity: O(n^2)
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int N = sc.nextInt();

        for (int i = 0; i < N; i++) {        // rows
            for (int j = 0; j < N; j++) {    // columns
                System.out.print("* ");
            }
            System.out.println();            // next line
        }

        sc.close();
    }
}
