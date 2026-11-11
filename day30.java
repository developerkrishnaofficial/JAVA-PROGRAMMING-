import java.util.Scanner;

public class day30 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        Q5();

    }

    // Q1. Demonstrate Call by Value (Swapping two numbers inside a method and showing original values remain unchanged).
    static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        System.out.println("Inside swap method -> a: " + a + ", b: " + b);
    }

    static void Q1() {
        int a = 5;
        int b = 10;
        System.out.println("Before swap -> a: " + a + ", b: " + b);
        swap(a, b);
        System.out.println("After swap in main -> a: " + a + ", b: " + b);
    }

    // Q2. Find the product of two numbers using a function.
    static int multiply(int a, int b) {
        return a * b;
    }

    static void Q2() {
        System.out.print("Enter two numbers to multiply: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int prod = multiply(x, y);
        System.out.println("Product = " + prod);
    }

    // Helper method for Factorial
    static int calculateFactorial(int n) {
        int f = 1;
        for (int i = 1; i <= n; i++) {
            f *= i;
        }
        return f;
    }

    // Q3. Calculate Binomial Coefficient (nCr) using functions.
    static int calculateBinomialCoeff(int n, int r) {
        int factN = calculateFactorial(n);
        int factR = calculateFactorial(r);
        int factNR = calculateFactorial(n - r);

        return factN / (factR * factNR);
    }

    static void Q3() {
        System.out.print("Enter n and r for Binomial Coefficient (nCr): ");
        int n = sc.nextInt();
        int r = sc.nextInt();
        
        if (n >= r && r >= 0) {
            int result = calculateBinomialCoeff(n, r);
            System.out.println("Binomial Coefficient (" + n + "C" + r + ") = " + result);
        } else {
            System.out.println("Invalid input! Ensure n >= r >= 0.");
        }
    }

    // Overloaded sum methods (using different data types)
    static int add(int a, int b) {
        return a + b;
    }

    static float add(float a, float b) {
        return a + b;
    }

    // Q4. Demonstrate Function Overloading using different data types (int vs float).
    static void Q4() {
        System.out.println("Sum of integers (5 and 5): " + add(5, 5));
        System.out.println("Sum of floats (3.4f and 3.4f): " + add(3.4f, 3.4f));
    }

    // Helper method to check prime
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Q5. Check if a number is prime using a function and print all primes up to N.
    static void Q5() {
        System.out.print("Enter a number to check prime: ");
        int num = sc.nextInt();
        
        if (isPrime(num)) {
            System.out.println(num + " is a Prime number.");
        } else {
            System.out.println(num + " is NOT a Prime number.");
        }
    }
}
