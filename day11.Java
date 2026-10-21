import java.util.Scanner;

public class day11 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        Q5();
        // Q6();
        // Q7();
        // Q8();
        // Q9();
        // Q10();
        // Q11();
        // Q12();
        // Q13();
        // Q14();
        // Q15();

    }

    // Q1. Print numbers from 1 to 10 using do-while loop.
    static void Q1() {
        int i = 1;
        do {
            System.out.println(i);
            i++;
        } while (i <= 10);
    }

    // Q2. Print numbers from 10 to 1 using do-while loop.
    static void Q2() {
        int i = 10;
        do {
            System.out.println(i);
            i--;
        } while (i >= 1);
    }

    // Q3. Print even numbers from 1 to 20 using do-while loop.
    static void Q3() {
        int i = 2;
        do {
            System.out.println(i);
            i += 2;
        } while (i <= 20);
    }

    // Q4. Print odd numbers from 1 to 20 using do-while loop.
    static void Q4() {
        int i = 1;
        do {
            System.out.println(i);
            i += 2;
        } while (i <= 20);
    }

    // Q5. Find sum of numbers from 1 to N using do-while loop.
    static void Q5() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        int sum = 0;
        int i = 1;

        do {
            sum += i;
            i++;
        } while (i <= n);

        System.out.println("Sum is: " + sum);
    }

    // Q6. Print multiplication table of a number using do-while loop.
    static void Q6() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int i = 1;

        do {
            System.out.println(n + " x " + i + " = " + (n * i));
            i++;
        } while (i <= 10);
    }

    // Q7. Count digits of a number using do-while loop.
    static void Q7() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        n = Math.abs(n);
        int count = 0;

        do {
            count++;
            n = n / 10;
        } while (n > 0);

        System.out.println("Total digits: " + count);
    }

    // Q8. Find sum of digits of a number using do-while loop.
    static void Q8() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        n = Math.abs(n);
        int sum = 0;

        do {
            int digit = n % 10;
            sum += digit;
            n = n / 10;
        } while (n > 0);

        System.out.println("Sum of digits: " + sum);
    }

    // Q9. Reverse a number and store it in another variable using do-while loop.
    static void Q9() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int reverse = 0;

        do {
            int lastDigit = n % 10;
            reverse = reverse * 10 + lastDigit;
            n = n / 10;
        } while (n > 0);

        System.out.println("Reverse is: " + reverse);
    }

    // Q10. Check whether a number is palindrome using do-while loop.
    static void Q10() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Not Palindrome");
            return;
        }

        int original = n;
        int reverse = 0;

        do {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n = n / 10;
        } while (n > 0);

        if (original == reverse) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }

    // Q11. Keep taking numbers from user until 0 is entered and find their sum using do-while loop.
    static void Q11() {
        int sum = 0;
        int num;

        do {
            System.out.print("Enter a number (0 to stop): ");
            num = sc.nextInt();
            sum += num;
        } while (num != 0);

        System.out.println("Total sum: " + sum);
    }

    // Q12. Simple menu-driven program using do-while loop.
    static void Q12() {
        int choice;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Say Hello");
            System.out.println("2. Say Bye");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Hello, Krishna!");
                    break;
                case 2:
                    System.out.println("Goodbye!");
                    break;
                case 3:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 3);
    }

    // Q13. Password validator using do-while loop (correct password: "1234").
    static void Q13() {
        int password;
        do {
            System.out.print("Enter 4-digit PIN: ");
            password = sc.nextInt();
            if (password != 1234) {
                System.out.println("Incorrect PIN! Try again.");
            }
        } while (password != 1234);

        System.out.println("Access Granted!");
    }

    // Q14. Find factorial of a number using do-while loop.
    static void Q14() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Factorial not defined for negative numbers.");
            return;
        }

        long fact = 1;
        int i = 1;

        if (n > 0) {
            do {
                fact *= i;
                i++;
            } while (i <= n);
        }

        System.out.println("Factorial is: " + fact);
    }

    // Q15. Find GCD (HCF) of two numbers using do-while loop (Euclidean algorithm).
    static void Q15() {
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        do {
            int temp = b;
            b = a % b;
            a = temp;
        } while (b != 0);

        System.out.println("GCD is: " + a);
    }
}
