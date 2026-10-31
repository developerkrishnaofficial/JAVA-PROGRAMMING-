import java.util.Scanner;

public class day22 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        Q5();

    }

    // Helper function to calculate factorial
    static int findFactorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // Q1. Find the factorial of a number using a function.
    static void Q1() {
        System.out.print("Enter a number to find factorial: ");
        int n = sc.nextInt();
        int result = findFactorial(n);
        System.out.println("Factorial of " + n + " is: " + result);
    }

    // Q2. Calculate Binomial Coefficient (nCr) using a function.
    static void Q2() {
        System.out.print("Enter n and r: ");
        int n = sc.nextInt();
        int r = sc.nextInt();

        int factN = findFactorial(n);
        int factR = findFactorial(r);
        int factNR = findFactorial(n - r);

        int binCoeff = factN / (factR * factNR);
        System.out.println("Binomial Coefficient (nCr) is: " + binCoeff);
    }

    // Helper function to check prime
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // Q3. Check if a number is prime using a function.
    static void Q3() {
        System.out.print("Enter a number to check prime: ");
        int n = sc.nextInt();
        if (isPrime(n)) {
            System.out.println(n + " is a Prime number.");
        } else {
            System.out.println(n + " is not a Prime number.");
        }
    }

    // Q4. Print all prime numbers in a given range using functions.
    static void Q4() {
        System.out.print("Enter range starting point: ");
        int start = sc.nextInt();
        System.out.print("Enter range ending point: ");
        int end = sc.nextInt();

        System.out.println("Prime numbers between " + start + " and " + end + ":");
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    // Overloaded sum methods
    static int sum(int a, int b) {
        return a + b;
    }

    static int sum(int a, int b, int c) {
        return a + b + c;
    }

    static double sum(double a, double b) {
        return a + b;
    }

    // Q5. Demonstrate Function Overloading with different parameters and types.
    static void Q5() {
        System.out.println("Sum of 2 and 3 (2 integers): " + sum(2, 3));
        System.out.println("Sum of 1, 2, and 3 (3 integers): " + sum(1, 2, 3));
        System.out.println("Sum of 5.5 and 4.2 (2 doubles): " + sum(5.5, 4.2));
    }
}
