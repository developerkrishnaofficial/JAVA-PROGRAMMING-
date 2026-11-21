import java.util.Scanner;

public class day33 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        Q5();

    }

    // Helper method to reverse a number
    static int reverseNumber(int n) {
        int rev = 0;
        while (n != 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }
        return rev;
    }

    // Q1. Check if a number is an Adam Number
    // (A number whose square reversed equals the square of its reverse, e.g., 12 -> 12^2 = 144 -> rev(144) = 441; rev(12) = 21 -> 21^2 = 441).
    static void Q1() {
        System.out.print("Enter a number to check Adam Number: ");
        int n = sc.nextInt();

        int sqOriginal = n * n;
        int revSqOriginal = reverseNumber(sqOriginal);

        int revN = reverseNumber(n);
        int sqRevN = revN * revN;

        if (revSqOriginal == sqRevN) {
            System.out.println(n + " is an Adam Number.");
        } else {
            System.out.println(n + " is NOT an Adam Number.");
        }
    }

    // Helper method to count digits in a number
    static int countDigits(int n) {
        if (n == 0) return 1;
        int count = 0;
        while (n != 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    // Q2. Check if a number is a Disarium Number
    // (Sum of its digits powered with their respective positions equals the number, e.g., 135 -> 1^1 + 3^2 + 5^3 = 1 + 9 + 125 = 135).
    static boolean isDisarium(int n) {
        int totalDigits = countDigits(n);
        int temp = n;
        int sum = 0;

        for (int pos = totalDigits; pos >= 1; pos--) {
            int digit = temp % 10;
            int powVal = 1;
            for (int i = 1; i <= pos; i++) {
                powVal *= digit;
            }
            sum += powVal;
            temp /= 10;
        }
        return sum == n;
    }

    static void Q2() {
        System.out.print("Enter a number to check Disarium Number: ");
        int n = sc.nextInt();

        if (isDisarium(n)) {
            System.out.println(n + " is a Disarium Number.");
        } else {
            System.out.println(n + " is NOT a Disarium Number.");
        }
    }

    // Helper method to find GCD of two numbers
    static int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // Q3. Find GCD and LCM of two numbers using modular helper functions.
    static void Q3() {
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int gcd = findGCD(a, b);
        int lcm = (a * b) / gcd;

        System.out.println("GCD of " + a + " and " + b + " = " + gcd);
        System.out.println("LCM of " + a + " and " + b + " = " + lcm);
    }

    // Overloaded methods to print a single character or a number N times
    static void printPattern(char ch, int times) {
        for (int i = 1; i <= times; i++) {
            System.out.print(ch + " ");
        }
        System.out.println();
    }

    static void printPattern(int num, int times) {
        for (int i = 1; i <= times; i++) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Q4. Demonstrate Function Overloading to print repeated characters or numbers.
    static void Q4() {
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);
        System.out.print("How many times to print? ");
        int cTimes = sc.nextInt();
        printPattern(ch, cTimes);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.print("How many times to print? ");
        int nTimes = sc.nextInt();
        printPattern(num, nTimes);
    }

    // Q5. Menu-driven Number Logic Suite using do-while, switch-case, and methods.
    static void Q5() {
        int choice;
        do {
            System.out.println("\n--- Day 33 Logic Suite ---");
            System.out.println("1. Reverse a Number");
            System.out.println("2. Count Digits in a Number");
            System.out.println("3. Check Disarium Number");
            System.out.println("4. Exit");
            System.out.print("Enter choice (1-4): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number: ");
                    int n1 = sc.nextInt();
                    System.out.println("Reversed = " + reverseNumber(n1));
                    break;

                case 2:
                    System.out.print("Enter number: ");
                    int n2 = sc.nextInt();
                    System.out.println("Total Digits = " + countDigits(n2));
                    break;

                case 3:
                    System.out.print("Enter number: ");
                    int n3 = sc.nextInt();
                    if (isDisarium(n3)) {
                        System.out.println(n3 + " is a Disarium Number.");
                    } else {
                        System.out.println(n3 + " is NOT a Disarium Number.");
                    }
                    break;

                case 4:
                    System.out.println("Exiting Day 33 suite. Keep going!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
    }
}
