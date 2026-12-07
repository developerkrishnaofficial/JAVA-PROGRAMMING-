import java.util.Scanner;

public class day35 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        Q5();

    }

    // Helper method to check if a number is a palindrome
    static boolean isPalindromeNum(int n) {
        int original = n;
        int rev = 0;
        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }
        return original == rev;
    }

    // Helper method to check if a number is prime
    static boolean isPrimeCheck(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Q1. Check if a number is a Palindromic Prime (both prime and palindrome, e.g., 131).
    static void Q1() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (isPrimeCheck(n) && isPalindromeNum(n)) {
            System.out.println(n + " is a Palindromic Prime number.");
        } else {
            System.out.println(n + " is NOT a Palindromic Prime number.");
        }
    }

    // Helper method to compute sum of digits
    static int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    // Q2. Check if a number is a Magic Number
    // (Repeatedly sum digits until a single digit remains; if the single digit is 1, it's a Magic Number, e.g., 19 -> 1+9=10 -> 1+0=1).
    static void Q2() {
        System.out.print("Enter a number to check Magic Number: ");
        int n = sc.nextInt();
        int temp = n;

        while (temp > 9) {
            temp = digitSum(temp);
        }

        if (temp == 1) {
            System.out.println(n + " is a Magic Number.");
        } else {
            System.out.println(n + " is NOT a Magic Number.");
        }
    }

    // Helper method to compute factorial of a single digit
    static int digitFactorial(int d) {
        int fact = 1;
        for (int i = 1; i <= d; i++) {
            fact *= i;
        }
        return fact;
    }

    // Q3. Check if a number is a Krishnamurthy / Strong Number using helper methods.
    static boolean isStrongNumber(int n) {
        if (n <= 0) return false;
        int temp = n;
        int sum = 0;
        while (temp > 0) {
            int digit = temp % 10;
            sum += digitFactorial(digit);
            temp /= 10;
        }
        return sum == n;
    }

    static void Q3() {
        System.out.print("Enter a number to check Strong Number: ");
        int n = sc.nextInt();
        if (isStrongNumber(n)) {
            System.out.println(n + " is a Strong Number.");
        } else {
            System.out.println(n + " is NOT a Strong Number.");
        }
    }

    // Overloaded methods to compute square or cube of an integer
    static long computePower(int num) {
        return (long) num * num; // Square by default
    }

    static long computePower(int num, int exp) {
        long res = 1;
        for (int i = 1; i <= exp; i++) {
            res *= num;
        }
        return res;
    }

    // Q4. Demonstrate Function Overloading for square (1 arg) vs custom exponent (2 args).
    static void Q4() {
        System.out.print("Enter a number to find square: ");
        int n = sc.nextInt();
        System.out.println("Square of " + n + " = " + computePower(n));

        System.out.print("Enter exponent to raise " + n + " to: ");
        int exp = sc.nextInt();
        System.out.println(n + "^" + exp + " = " + computePower(n, exp));
    }

    // Q5. Menu-driven Number Lab using do-while, switch-case, and modular functions.
    static void Q5() {
        int choice;
        do {
            System.out.println("\n--- Day 35 Number Lab ---");
            System.out.println("1. Check Palindromic Prime");
            System.out.println("2. Check Strong Number");
            System.out.println("3. Sum of Digits");
            System.out.println("4. Exit");
            System.out.print("Enter choice (1-4): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number: ");
                    int n1 = sc.nextInt();
                    if (isPrimeCheck(n1) && isPalindromeNum(n1)) {
                        System.out.println(n1 + " is a Palindromic Prime.");
                    } else {
                        System.out.println(n1 + " is NOT a Palindromic Prime.");
                    }
                    break;

                case 2:
                    System.out.print("Enter number: ");
                    int n2 = sc.nextInt();
                    if (isStrongNumber(n2)) {
                        System.out.println(n2 + " is a Strong Number.");
                    } else {
                        System.out.println(n2 + " is NOT a Strong Number.");
                    }
                    break;

                case 3:
                    System.out.print("Enter number: ");
                    int n3 = sc.nextInt();
                    System.out.println("Sum of digits = " + digitSum(n3));
                    break;

                case 4:
                    System.out.println("Exiting Day 35 lab. Keep practicing!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
    }
}
