import java.util.Scanner;

public class day32 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        Q5();

    }

    // Overloaded methods to calculate the area of different shapes
    static double calculateArea(double side) { // Square
        return side * side;
    }

    static double calculateArea(double length, double breadth) { // Rectangle
        return length * breadth;
    }

    static double calculateArea(double radius, boolean isCircle) { // Circle
        return Math.PI * radius * radius;
    }

    // Q1. Demonstrate Function Overloading by calculating areas of Square, Rectangle, and Circle.
    static void Q1() {
        System.out.println("Area of Square (side = 5.0): " + calculateArea(5.0));
        System.out.println("Area of Rectangle (length = 4.0, breadth = 6.0): " + calculateArea(4.0, 6.0));
        System.out.println("Area of Circle (radius = 3.0): " + calculateArea(3.0, true));
    }

    // Helper method to find sum of digits using functions
    static int getSumOfDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    // Q2. Check if a number is divisible by the sum of its digits (Harshad number check using a method).
    static void Q2() {
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int sum = getSumOfDigits(num);

        if (sum != 0 && num % sum == 0) {
            System.out.println(num + " is divisible by the sum of its digits (" + sum + ").");
        } else {
            System.out.println(num + " is NOT divisible by the sum of its digits (" + sum + ").");
        }
    }

    // Helper method to check Palindrome
    static boolean isPalindrome(int n) {
        int original = n, rev = 0;
        while (n > 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }
        return original == rev;
    }

    // Q3. Print all Palindrome numbers between a given range [start to end] using a method.
    static void Q3() {
        System.out.print("Enter range starting point: ");
        int start = sc.nextInt();
        System.out.print("Enter range ending point: ");
        int end = sc.nextInt();

        System.out.println("Palindrome numbers between " + start + " and " + end + ":");
        for (int i = start; i <= end; i++) {
            if (isPalindrome(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    // Helper method for power calculation (base^exp)
    static int power(int base, int exp) {
        int result = 1;
        for (int i = 1; i <= exp; i++) {
            result *= base;
        }
        return result;
    }

    // Q4. Check if a number is an Armstrong number using a separate helper method for power and digit counting.
    static boolean isArmstrong(int n) {
        int temp = n, digits = 0, sum = 0;
        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        temp = n;
        while (temp > 0) {
            int digit = temp % 10;
            sum += power(digit, digits);
            temp /= 10;
        }
        return sum == n;
    }

    static void Q4() {
        System.out.print("Enter a number to check Armstrong: ");
        int num = sc.nextInt();
        if (isArmstrong(num)) {
            System.out.println(num + " is an Armstrong number.");
        } else {
            System.out.println(num + " is not an Armstrong number.");
        }
    }

    // Q5. Menu-driven Function Hub using switch-case and methods (Factorial, Prime Check, Even/Odd).
    static void Q5() {
        int choice;
        do {
            System.out.println("\n--- Method-Driven Menu Hub ---");
            System.out.println("1. Check Even or Odd");
            System.out.println("2. Check Prime Number");
            System.out.println("3. Check Palindrome Number");
            System.out.println("4. Exit");
            System.out.print("Enter choice (1-4): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter a number: ");
                    int n1 = sc.nextInt();
                    if (n1 % 2 == 0) System.out.println(n1 + " is Even.");
                    else System.out.println(n1 + " is Odd.");
                    break;

                case 2:
                    System.out.print("Enter a number: ");
                    int n2 = sc.nextInt();
                    boolean prime = true;
                    if (n2 <= 1) prime = false;
                    for (int i = 2; i <= Math.sqrt(n2); i++) {
                        if (n2 % i == 0) { prime = false; break; }
                    }
                    if (prime) System.out.println(n2 + " is Prime.");
                    else System.out.println(n2 + " is Not Prime.");
                    break;

                case 3:
                    System.out.print("Enter a number: ");
                    int n3 = sc.nextInt();
                    if (isPalindrome(n3)) System.out.println(n3 + " is Palindrome.");
                    else System.out.println(n3 + " is Not Palindrome.");
                    break;

                case 4:
                    System.out.println("Exiting menu hub. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
    }
}
