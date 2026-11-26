import java.util.Scanner;

public class day34 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        Q5();

    }

    // Helper method to find sum of proper divisors
    static int sumOfDivisors(int n) {
        int sum = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }
        return sum;
    }

    // Q1. Check if two numbers are Amicable Numbers
    // (Sum of proper divisors of A equals B, and sum of proper divisors of B equals A, e.g., 220 and 284).
    static void Q1() {
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (sumOfDivisors(a) == b && sumOfDivisors(b) == a) {
            System.out.println(a + " and " + b + " are Amicable Numbers.");
        } else {
            System.out.println(a + " and " + b + " are NOT Amicable Numbers.");
        }
    }

    // Helper method to check if a number is prime
    static boolean isPrimeNum(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Q2. Check if a number is a Circular Prime up to 2 digits (or general prime check + digit rotation logic using math)
    // Here: check if a number is prime AND its reversed number is also prime (Emirp / reversible prime logic).
    static void Q2() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int temp = n;
        int rev = 0;
        while (temp != 0) {
            rev = rev * 10 + (temp % 10);
            temp /= 10;
        }

        if (isPrimeNum(n) && isPrimeNum(rev)) {
            System.out.println(n + " is Prime and its reverse (" + rev + ") is also Prime.");
        } else {
            System.out.println(n + " does not satisfy both Prime and Reverse-Prime condition.");
        }
    }

    // Helper method to calculate power
    static long powerVal(int base, int exp) {
        long res = 1;
        for (int i = 1; i <= exp; i++) {
            res *= base;
        }
        return res;
    }

    // Q3. Find the Nth Fibonacci term using a dedicated helper function.
    static int nthFibonacci(int n) {
        if (n <= 0) return -1;
        if (n == 1) return 0;
        if (n == 2) return 1;

        int prev2 = 0, prev1 = 1, curr = 0;
        for (int i = 3; i <= n; i++) {
            curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return curr;
    }

    static void Q3() {
        System.out.print("Enter position N (e.g., 6): ");
        int n = sc.nextInt();
        int ans = nthFibonacci(n);

        if (ans == -1) {
            System.out.println("Please enter N >= 1.");
        } else {
            System.out.println("Fibonacci term at position " + n + " is: " + ans);
        }
    }

    // Overloaded methods to find max of 2 or 3 numbers
    static int maxOf(int a, int b) {
        return (a > b) ? a : b;
    }

    static int maxOf(int a, int b, int c) {
        return maxOf(maxOf(a, b), c);
    }

    // Q4. Demonstrate Function Overloading by reusing maxOf(a, b) inside maxOf(a, b, c).
    static void Q4() {
        System.out.print("Enter two numbers: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println("Max of two: " + maxOf(x, y));

        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println("Max of three: " + maxOf(a, b, c));
    }

    // Q5. Menu-driven Number Checker using do-while, switch-case, and helper methods.
    static void Q5() {
        int choice;
        do {
            System.out.println("\n--- Day 34 Number Checker ---");
            System.out.println("1. Sum of Proper Divisors");
            System.out.println("2. Nth Fibonacci Number");
            System.out.println("3. Power Calculation (base^exp)");
            System.out.println("4. Exit");
            System.out.print("Enter choice (1-4): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number: ");
                    int n1 = sc.nextInt();
                    System.out.println("Sum of proper divisors = " + sumOfDivisors(n1));
                    break;

                case 2:
                    System.out.print("Enter term position N: ");
                    int n2 = sc.nextInt();
                    System.out.println("Nth Fibonacci = " + nthFibonacci(n2));
                    break;

                case 3:
                    System.out.print("Enter base: ");
                    int base = sc.nextInt();
                    System.out.print("Enter exponent: ");
                    int exp = sc.nextInt();
                    System.out.println("Result = " + powerVal(base, exp));
                    break;

                case 4:
                    System.out.println("Exiting Day 34 menu. Good luck!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
    }
}
