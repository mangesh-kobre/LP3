//DAA 1
import java.util.Scanner;

public class FibonacciRecursive {

    // Recursive function to calculate nth Fibonacci number
    static int fibRecursive(int n) {
        if (n <= 1)
            return n;
        return fibRecursive(n - 1) + fibRecursive(n - 2);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        System.out.println("Fibonacci Series (Recursive):");
        for (int i = 0; i < n; i++) {
            System.out.print(fibRecursive(i) + " ");
        }
        System.out.println();
        sc.close();
    }
}

// Time Complexity (Recursive)

// Exponential → O(2ⁿ)

// Because each call makes two more calls → tree grows exponentially.

// Space Complexity (Recursive)

// O(n) because of recursion call stack depth.