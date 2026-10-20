import java.util.Scanner;

public class day10 {

static Scanner sc = new Scanner(System.in);

public static void main(String[] args) {

    // Q1();
    // Q2();
    // Q3();
    // Q4();
    // Q5();
    // Q6();
    // Q7();
    Q8();
    // Q9();
    // Q10();
    // Q11();
    // Q12();
    // Q13();
    // Q14();

}

// Q1. Print "Ganpati Bappa Morya" 101 times using for loop.
static void Q1() {
    for (int i = 1; i <= 101; i++) {
        System.out.println("Ganpati Bappa Morya");
    }
}

// Q2. Print square star pattern.
static void Q2() {
    for (int i = 1; i <= 4; i++) {
        System.out.println("****");
    }
}

// Q3. Print reverse of a number.
static void Q3() {
    int n = 10899;

    while (n > 0) {
        int lastDigit = n % 10;
        System.out.print(lastDigit);
        n = n / 10;
    }

    System.out.println();
}

// Q4. Reverse a number and store it in another variable.
static void Q4() {
    int n = 10899;
    int reverse = 0;

    while (n > 0) {
        int lastDigit = n % 10;
        reverse = reverse * 10 + lastDigit;
        n = n / 10;
    }

    System.out.println("Reverse is: " + reverse);
}

// Q5. Print numbers from 1 to 10.
static void Q5() {
    for (int i = 1; i <= 10; i++) {
        System.out.println(i);
    }
}

// Q6. Print numbers from 10 to 1.
static void Q6() {
    for (int i = 10; i >= 1; i--) {
        System.out.println(i);
    }
}

// Q7. Print even numbers from 1 to 20.
static void Q7() {
    for (int i = 2; i <= 20; i += 2) {
        System.out.println(i);
    }
}

// Q8. Print odd numbers from 1 to 20.
static void Q8() {
    for (int i = 1; i <= 20; i += 2) {
        System.out.println(i);
    }
}

// Q9. Find sum of numbers from 1 to N.
static void Q9() {
    System.out.print("Enter N: ");
    int n = sc.nextInt();
    int sum = 0;

    for (int i = 1; i <= n; i++) {
        sum += i;
    }

    System.out.println("Sum is: " + sum);
}

// Q10. Print multiplication table of a number.
static void Q10() {
    System.out.print("Enter a number: ");
    int n = sc.nextInt();

    for (int i = 1; i <= 10; i++) {
        System.out.println(n + " x " + i + " = " + (n * i));
    }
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

// Q12. Find sum of digits of a number.
static void Q12() {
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

// Q13. Find factorial of a number.
static void Q13() {
    System.out.print("Enter a number: ");
    int n = sc.nextInt();

    if (n < 0) {
        System.out.println("Factorial is not defined for negative numbers.");
        return;
    }

    long fact = 1;

    for (int i = 1; i <= n; i++) {
        fact = fact * i;
    }

    System.out.println("Factorial is: " + fact);
}

// Q14. Check whether a number is palindrome.
static void Q14() {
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
