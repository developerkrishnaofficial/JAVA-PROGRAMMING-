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

    // Q1. Check if a year is a Leap Year or not using if-else.
    static void Q1() {
        System.out.print("Enter a year: ");
        int year = sc.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }
    }

    // Q2. Create a simple calculator using switch-case (+, -, *, /, %).
    static void Q2() {
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /, %): ");
        char op = sc.next().charAt(0);

        switch (op) {
            case '+':
                System.out.println("Result: " + (a + b));
                break;
            case '-':
                System.out.println("Result: " + (a - b));
                break;
            case '*':
                System.out.println("Result: " + (a * b));
                break;
            case '/':
                if (b != 0) {
                    System.out.println("Result: " + (a / b));
                } else {
                    System.out.println("Error! Division by zero.");
                }
                break;
            case '%':
                System.out.println("Result: " + (a % b));
                break;
            default:
                System.out.println("Invalid operator!");
        }
    }

    // Q3. Find the factorial of a number using a for loop.
    static void Q3() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        long fact = 1;

        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        System.out.println("Factorial of " + n + " is: " + fact);
    }

    // Q4. Count the number of digits in an integer using a while loop.
    static void Q4() {
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();
        int count = 0;
        int temp = n;

        if (n == 0) {
            count = 1;
        } else {
            while (n != 0) {
                n = n / 10;
                count++;
            }
        }

        System.out.println("Total digits in " + temp + " = " + count);
    }

    // Q5. Find the sum of all even numbers between 1 and N using a loop and if-else.
    static void Q5() {
        System.out.print("Enter value of N: ");
        int n = sc.nextInt();
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }

        System.out.println("Sum of all even numbers from 1 to " + n + " is: " + sum);
    }
}
