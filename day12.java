import java.util.Scanner;

public class day12 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1(); // For Loop: Squares of numbers
        // Q2(); 
        // Q3(); 
        // Q4(); // While Loop: Powers of 2
        // Q5(); 
        // Q6(); 
        // Q7(); // Do-While Loop
        // Q8();
        // Q9();
        Q10();   

    }

    // Q1. (For Loop) Print squares of numbers from 1 to 10.
    static void Q1() {
        System.out.println("Squares from 1 to 10:");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i + " * " + i + " = " + (i * i));
        }
    }

    // Q2. (For Loop) Print a right-angled triangle star pattern.
    static void Q2() {
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // Q3. (For Loop) Print Fibonacci series up to N terms.
    static void Q3() {
        System.out.print("Enter number of terms for Fibonacci: ");
        int n = sc.nextInt();
        int t1 = 0, t2 = 1;
        
        System.out.print("Fibonacci Series: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(t1 + " ");
            int nextTerm = t1 + t2;
            t1 = t2;
            t2 = nextTerm;
        }
        System.out.println();
    }

    // Q4. (While Loop) Print powers of 2 up to N limit.
    static void Q4() {
        System.out.print("Enter limit N for powers of 2: ");
        int n = sc.nextInt();
        int power = 1;

        System.out.print("Powers of 2: ");
        while (power <= n) {
            System.out.print(power + " ");
            power *= 2;
        }
        System.out.println();
    }

    // Q5. (While Loop) Find Least Common Multiple (LCM) of two numbers.
    static void Q5() {
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        
        int max = (a > b) ? a : b;
        int lcm = max;

        while (true) {
            if (lcm % a == 0 && lcm % b == 0) {
                break;
            }
            lcm++;
        }
        System.out.println("LCM of " + a + " and " + b + " is: " + lcm);
    }

    // Q6. (While Loop) Check whether a number is a prime number.
    static void Q6() {
        System.out.print("Enter a number to check prime: ");
        int n = sc.nextInt();

        if (n <= 1) {
            System.out.println("Not a Prime Number");
            return;
        }

        int i = 2;
        boolean isPrime = true;

        while (i <= n / 2) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
            i++;
        }

        if (isPrime) {
            System.out.println(n + " is a Prime Number");
        } else {
            System.out.println(n + " is not a Prime Number");
        }
    }

    // Q7. (Do-While Loop) Number guessing mini-game simulation.
    static void Q7() {
        int target = 42; // Secret number
        int guess;

        do {
            System.out.print("Guess the secret number (1 to 100): ");
            guess = sc.nextInt();

            if (guess > target) {
                System.out.println("Too high! Try again.");
            } else if (guess < target) {
                System.out.println("Too low! Try again.");
            }
        } while (guess != target);

        System.out.println("Congratulations! You guessed the correct number.");
    }

    // Q8. (Do-While Loop) ATM PIN verification simulation (max 3 attempts).
    static void Q8() {
        int correctPin = 9876;
        int pin;
        int attempts = 0;

        do {
            System.out.print("Enter your 4-digit ATM PIN: ");
            pin = sc.nextInt();
            attempts++;

            if (pin == correctPin) {
                System.out.println("Access Granted! Welcome.");
                return;
            } else {
                System.out.println("Incorrect PIN. Attempts left: " + (3 - attempts));
            }
        } while (attempts < 3);

        System.out.println("Card Blocked! Too many incorrect attempts.");
    }

    // Q9. (Do-While Loop) Check if a number is an Armstrong number.
    static void Q9() {
        System.out.print("Enter a 3-digit number: ");
        int n = sc.nextInt();
        int original = n;
        int sum = 0;

        do {
            int digit = n % 10;
            sum += (digit * digit * digit);
            n = n / 10;
        } while (n > 0);

        if (sum == original) {
            System.out.println(original + " is an Armstrong Number.");
        } else {
            System.out.println(original + " is not an Armstrong Number.");
        }
    }

    // Q10. (Do-While Loop) Interactive calculator menu.
    static void Q10() {
        int choice;
        do {
            System.out.println("\n--- CALCULATOR MENU ---");
            System.out.println("1. Add two numbers");
            System.out.println("2. Multiply two numbers");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter two numbers: ");
                double a = sc.nextDouble();
                double b = sc.nextDouble();
                System.out.println("Result (Sum): " + (a + b));
            } else if (choice == 2) {
                System.out.print("Enter two numbers: ");
                double a = sc.nextDouble();
                double b = sc.nextDouble();
                System.out.println("Result (Product): " + (a * b));
            } else if (choice == 3) {
                System.out.println("Exiting calculator. Goodbye!");
            } else {
                System.out.println("Invalid choice! Please choose between 1 to 3.");
            }
        } while (choice != 3);
    }
}
