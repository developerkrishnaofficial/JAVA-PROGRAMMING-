import java.util.Scanner;

public class day19 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        // Q5();
        // Q6();
        // Q7();
        // Q8();
        // Q9();
        Q10();

    }

    // Q1. Break statement: Exit the loop when i reaches 7.
    static void Q1() {
        for (int i = 1; i <= 10; i++) {
            if (i == 7) {
                break;
            }
            System.out.println(i);
        }
        System.out.println("Exited the loop using break.");
    }

    // Q2. Break with do-while: Keep entering numbers until the user enters a negative number.
    static void Q2() {
        do {
            System.out.print("Enter a number (negative to exit): ");
            int n = sc.nextInt();
            if (n < 0) {
                System.out.println("Negative number entered. Exiting loop!");
                break;
            }
            System.out.println("You entered: " + n);
        } while (true);
    }

    // Q3. Break statement in real-world: Stop processing items if an item ID is 0 (sentinel value).
    static void Q3() {
        System.out.println("Enter item IDs (enter 0 to stop cart processing):");
        while (true) {
            int id = sc.nextInt();
            if (id == 0) {
                System.out.println("Cart closed. Processing checkout...");
                break;
            }
            System.out.println("Processed item ID: " + id);
        }
    }

    // Q4. Continue statement: Skip printing the number 5 in a loop from 1 to 10.
    static void Q4() {
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // Q5. Continue statement: Display all numbers from 1 to 20 except multiples of 3.
    static void Q5() {
        System.out.println("Numbers from 1 to 20 (skipping multiples of 3):");
        for (int i = 1; i <= 20; i++) {
            if (i % 3 == 0) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // Q6. Continue with user input: Keep taking numbers and display them except multiples of 5.
    static void Q6() {
        System.out.println("Enter numbers (enter 999 to stop the program):");
        do {
            int n = sc.nextInt();
            if (n == 999) {
                System.out.println("Program terminated.");
                break;
            }
            if (n % 5 == 0) {
                continue; // Skips printing if number is a multiple of 5
            }
            System.out.println("Valid number was: " + n);
        } while (true);
    }

    // Q7. Check if a number is prime or not (using Math.sqrt optimization).
    static void Q7() {
        System.out.print("Enter a number to check prime: ");
        int n = sc.nextInt();

        if (n <= 1) {
            System.out.println(n + " is neither prime nor composite.");
        } else if (n == 2) {
            System.out.println(n + " is a prime number.");
        } else {
            boolean isPrime = true;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.println(n + " is a prime number.");
            } else {
                System.out.println(n + " is not a prime number.");
            }
        }
    }

    // Q8. Print all prime numbers between 1 and N.
    static void Q8() {
        System.out.print("Enter upper limit N: ");
        int n = sc.nextInt();
        System.out.println("Prime numbers up to " + n + ":");

        for (int num = 2; num <= n; num++) {
            boolean isPrime = true;
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }

    // Q9. Combined use: Print numbers from 1 to 50, skip even numbers using continue, and break if number exceeds 35.
    static void Q9() {
        System.out.println("Processing numbers up to 50:");
        for (int i = 1; i <= 50; i++) {
            if (i > 35) {
                break; // Stop loop completely if i > 35
            }
            if (i % 2 == 0) {
                continue; // Skip even numbers
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // Q10. Menu-driven application using break: Simple login retry mechanism (max 3 attempts).
    static void Q10() {
        int correctPin = 1234;
        int attempts = 3;

        for (int i = 1; i <= attempts; i++) {
            System.out.print("Enter 4-digit PIN (Attempt " + i + " of 3): ");
            int enteredPin = sc.nextInt();

            if (enteredPin == correctPin) {
                System.out.println("Access Granted! Welcome.");
                break;
            } else {
                if (i == attempts) {
                    System.out.println("Account Locked! Too many incorrect attempts.");
                } else {
                    System.out.println("Incorrect PIN. Try again.");
                }
            }
        }
    }
}
