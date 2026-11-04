import java.util.Scanner;

public class day25 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        Q5();

    }

    // Q1. Calculate power of a number (base^exponent) using a loop.
    static void Q1() {
        System.out.print("Enter base number: ");
        int base = sc.nextInt();
        System.out.print("Enter exponent (power): ");
        int exp = sc.nextInt();

        long result = 1;
        for (int i = 1; i <= exp; i++) {
            result *= base;
        }

        System.out.println(base + "^" + exp + " = " + result);
    }

    // Q2. Count total number of prime numbers in a range [1 to N].
    static void Q2() {
        System.out.print("Enter upper limit N: ");
        int n = sc.nextInt();
        int primeCount = 0;

        for (int i = 2; i <= n; i++) {
            boolean isPrime = true;
            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                primeCount++;
            }
        }

        System.out.println("Total prime numbers between 1 and " + n + " = " + primeCount);
    }

    // Q3. Menu-driven program: Print factors or check prime using switch-case and loop.
    static void Q3() {
        int choice;
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Find Factors of a Number");
            System.out.println("2. Check Prime Number");
            System.out.println("3. Exit");
            System.out.print("Enter choice (1-3): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number: ");
                    int num1 = sc.nextInt();
                    System.out.print("Factors of " + num1 + ": ");
                    for (int i = 1; i <= num1; i++) {
                        if (num1 % i == 0) {
                            System.out.print(i + " ");
                        }
                    }
                    System.out.println();
                    break;

                case 2:
                    System.out.print("Enter number: ");
                    int num2 = sc.nextInt();
                    boolean isPrime = true;
                    if (num2 <= 1) isPrime = false;
                    for (int i = 2; i <= Math.sqrt(num2); i++) {
                        if (num2 % i == 0) {
                            isPrime = false;
                            break;
                        }
                    }
                    if (isPrime) {
                        System.out.println(num2 + " is Prime.");
                    } else {
                        System.out.println(num2 + " is Not Prime.");
                    }
                    break;

                case 3:
                    System.out.println("Exiting menu...");
                    break;

                default:
                    System.out.println("Invalid option! Try again.");
            }
        } while (choice != 3);
    }

    // [ADVANCED] Q4. Check if an N-digit number is an Armstrong number (using loops and Math.pow).
    static void Q4() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int temp = n;
        int digits = 0;
        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        temp = n;
        int sum = 0;
        while (temp > 0) {
            int lastDigit = temp % 10;
            sum += Math.pow(lastDigit, digits);
            temp /= 10;
        }

        if (sum == n) {
            System.out.println(n + " is an Armstrong Number.");
        } else {
            System.out.println(n + " is NOT an Armstrong Number.");
        }
    }

    // [ADVANCED] Q5. Print Pascal's Triangle up to N rows using nested loops and math combinations (nCr).
    static void Q5() {
        System.out.print("Enter number of rows for Pascal's Triangle: ");
        int rows = sc.nextInt();

        for (int i = 0; i < rows; i++) {
            // Print leading spaces for alignment
            for (int j = 0; j < rows - i - 1; j++) {
                System.out.print(" ");
            }

            int val = 1;
            for (int j = 0; j <= i; j++) {
                System.out.print(val + " ");
                val = val * (i - j) / (j + 1); // Formula to compute next term in row
            }
            System.out.println();
        }
    }
}
