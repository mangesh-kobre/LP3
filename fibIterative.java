//DAA 2
import java.util.Scanner;

public class fibIterative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int num = sc.nextInt();

        int a = 0;
        int b = 1;

        for (int i = 1; i <= num; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        sc.close();
    }
}


// Time Complexity (Iterative)

// O(n) — simple loop runs n times.

//  Space Complexity (Iterative)

// O(1) — only uses 3 variables.