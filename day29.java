import java.util.Scanner;

public class day29 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        Q5();

    }

    // Q1. Function with parameters to check if a number is Even or Odd.
    static void checkEvenOdd(int n) {
        if (n % 2 == 0) {
            System.out.println(n + " is Even.");
        } else {
            System.out.println(n + " is Odd.");
        }
    }

    static void Q1() {
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        checkEvenOdd(num); // Calling function with parameter
    }

    // Q2. Function with return type to calculate the factorial of a number.
    static long calculateFactorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact; // Returning result
    }

    static void Q2() {
        System.out.print("Enter a number to find factorial: ");
        int num = sc.nextInt();
        long result = calculateFactorial(num);
        System.out.println("Factorial = " + result);
    }

    // Q3. Function with return type (boolean) to check if a number is Prime.
    static boolean checkPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    static void Q3() {
        System.out.print("Enter a number to check prime: ");
        int num = sc.nextInt();
        if (checkPrime(num)) {
            System.out.println(num + " is a Prime number.");
        } else {
            System.out.println(num + " is not a Prime number.");
        }
    }

    // Q4. Function with multiple parameters and return type to find the maximum of three numbers.
    static int findMax(int a, int b, int c) {
        if (a >= b && a >= c) {
            return a;
        } else if (b >= a && b >= c) {
            return b;
        } else {
            return c;
        }
    }

    static void Q4() {
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int max = findMax(a, b, c);
        System.out.println("Maximum number is: " + max);
    }

    // Q5. Function to calculate Simple Interest using parameters and return type.
    static double calculateSimpleInterest(double principal, double rate, double time) {
        return (principal * rate * time) / 100.0;
    }

    static void Q5() {
        System.out.print("Enter Principal amount: ");
        double p = sc.nextDouble();
        System.out.print("Enter Rate of Interest: ");
        double r = sc.nextDouble();
        System.out.print("Enter Time (in years): ");
        double t = sc.nextDouble();

        double si = calculateSimpleInterest(p, r, t);
        System.out.println("Simple Interest = " + si);
    }
}
