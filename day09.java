import java.util.Scanner;

public class day09 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q0();
        // Q1();
        // Q2();
        // Q3();
        // Q4();
        // Q5();
        // Q6();
        // Q7();
        // Q8();
        // Q9();
        // Q10();
        // Q11();
        // Q12();
        // Q13();

    }

    // Q0. Print hello 5 times with numbers.
    static void Q0() {
        int i = 0;

        while (i < 5) {
            System.out.println("Hello");
            System.out.println(i);
            i++;
        }
    }

    // Q1. Print numbers from 1 to 10.
    static void Q1() {
        int no = 1;

        while (no <= 10) {
            System.out.println(no);
            no++;
        }
    }

    // Q2. Print numbers from 1 to N.
    static void Q2() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        int i = 1;

        while (i <= n) {
            System.out.println(i);
            i++;
        }
    }

    // Q3. Find sum of first N natural numbers.
    static void Q3() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        int sum = 0;
        int i = 1;

        while (i <= n) {
            sum += i;
            i++;
        }

        System.out.println("Sum is: " + sum);
    }

    // Q4. Print numbers from 10 to 1.
    static void Q4() {
        int i = 10;

        while (i >= 1) {
            System.out.println(i);
            i--;
        }
    }

    // Q5. Print even numbers from 1 to 20.
    static void Q5() {
        int i = 2;

        while (i <= 20) {
            System.out.println(i);
            i += 2;
        }
    }

    // Q6. Print odd numbers from 1 to 20.
    static void Q6() {
        int i = 1;

        while (i <= 20) {
            System.out.println(i);
            i += 2;
        }
    }

    // Q7. Print multiplication table of a number.
    static void Q7() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int i = 1;

        while (i <= 10) {
            System.out.println(n + " x " + i + " = " + (n * i));
            i++;
        }
    }

    // Q8. Count numbers from 1 to N.
    static void Q8() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        int i = 1;
        int count = 0;

        while (i <= n) {
            count++;
            i++;
        }

        System.out.println("Count is: " + count);
    }

    // Q9. Find factorial of a number.
    static void Q9() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int i = 1;
        long fact = 1;

        while (i <= n) {
            fact = fact * i;
            i++;
        }

        System.out.println("Factorial is: " + fact);
    }

    // Q10. Find sum of digits of a number.
    static void Q10() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        n = Math.abs(n);
        int sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum += digit;
            n = n / 10;
        }

        System.out.println("Sum of digits: " + sum);
    }

    // Q11. Count digits of a number.
    static void Q11() {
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

    // Q12. Reverse a number.
    static void Q12() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int reverse = 0;

        while (n != 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n = n / 10;
        }

        System.out.println("Reverse is: " + reverse);
    }

    // Q13. Check whether a number is palindrome.
    static void Q13() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Not Palindrome");
            return;
        }

        int original = n;
        int reverse = 0;

        while (n > 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n = n / 10;
        }

        if (original == reverse) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
