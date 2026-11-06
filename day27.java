import java.util.Scanner;

public class day27 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        Q5();

    }

    // Q1. Check if a number is a Neon Number 
    // (A number where the sum of digits of its square is equal to the number itself, e.g., 9 -> 9^2 = 81 -> 8+1 = 9).
    static void Q1() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int square = n * n;
        int sum = 0;

        int temp = square;
        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }

        if (sum == n) {
            System.out.println(n + " is a Neon Number.");
        } else {
            System.out.println(n + " is NOT a Neon Number.");
        }
    }

    // Q2. Find the LCM of two numbers using a loop.
    static void Q2() {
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

    // Q3. Print Fibonacci Series up to N terms using a loop.
    static void Q3() {
        System.out.print("Enter number of terms N: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a positive integer.");
            return;
        }

        int first = 0, second = 1;
        System.out.print("Fibonacci Series: ");

        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
    }

    // Q4. Check if a number is a Harshad (Niven) Number 
    // (An integer divisible by the sum of its digits, e.g., 18 -> 1+8=9, 18 is divisible by 9).
    static void Q4() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a positive number.");
            return;
        }

        int temp = n;
        int sum = 0;
        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }

        if (n % sum == 0) {
            System.out.println(n + " is a Harshad Number.");
        } else {
            System.out.println(n + " is NOT a Harshad Number.");
        }
    }

    // Q5. Menu-driven number tool using do-while loop and switch-case (Factorial, Reverse, Sum of digits).
    static void Q5() {
        int choice;
        do {
            System.out.println("\n--- Menu-Driven Number Tool ---");
            System.out.println("1. Find Factorial");
            System.out.println("2. Reverse Number");
            System.out.println("3. Sum of Digits");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter a number: ");
                    int num = sc.nextInt();
                    long fact = 1;
                    for (int i = 1; i <= num; i++) {
                        fact *= i;
                    }
                    System.out.println("Factorial = " + fact);
                    break;

                case 2:
                    System.out.print("Enter a number: ");
                    int n = sc.nextInt();
                    int rev = 0;
                    while (n != 0) {
                        rev = rev * 10 + (n % 10);
                        n /= 10;
                    }
                    System.out.println("Reversed Number = " + rev);
                    break;

                case 3:
                    System.out.print("Enter a number: ");
                    int val = sc.nextInt();
                    int sum = 0;
                    while (val > 0) {
                        sum += val % 10;
                        val /= 10;
                    }
                    System.out.println("Sum of Digits = " + sum);
                    break;

                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
    }
}
