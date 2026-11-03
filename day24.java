import java.util.Scanner;

public class day24 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        Q5();

    }

    // Q1. Check if a number is prime or not using a loop and if-else.
    static void Q1() {
        System.out.print("Enter a number to check prime: ");
        int n = sc.nextInt();

        if (n <= 1) {
            System.out.println(n + " is not a prime number.");
            return;
        }

        boolean isPrime = true;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            System.out.println(n + " is a Prime number.");
        } else {
            System.out.println(n + " is not a Prime number.");
        }
    }

    // Q2. Print the multiplication table of a given number using a for loop.
    static void Q2() {
        System.out.print("Enter a number for table: ");
        int n = sc.nextInt();

        System.out.println("Multiplication Table of " + n + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }

    // Q3. Reverse a given integer number using a while loop.
    static void Q3() {
        System.out.print("Enter a number to reverse: ");
        int n = sc.nextInt();
        int rev = 0;

        while (n != 0) {
            int rem = n % 10;
            rev = rev * 10 + rem;
            n /= 10;
        }

        System.out.println("Reversed number: " + rev);
    }

    // Q4. Find the sum of digits of a given number using a while loop.
    static void Q4() {
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();
        int sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum += digit;
            n /= 10;
        }

        System.out.println("Sum of digits = " + sum);
    }

    // Q5. Simple menu-driven program using a do-while loop and switch-case (Check even/odd repeatedly).
    static void Q5() {
        int choice;
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Check Even or Odd");
            System.out.println("2. Exit");
            System.out.print("Enter your choice (1 or 2): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter a number: ");
                    int num = sc.nextInt();
                    if (num % 2 == 0) {
                        System.out.println(num + " is Even.");
                    } else {
                        System.out.println(num + " is Odd.");
                    }
                    break;
                case 2:
                    System.out.println("Exiting program. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 2);
    }
}
