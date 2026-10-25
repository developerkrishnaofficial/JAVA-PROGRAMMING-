import java.util.Scanner;

public class day15 {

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

    // Q1. Store and print student name, age, and CGPA.
    static void Q1() {
        System.out.print("Enter student name: ");
        String name = sc.next();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Enter CGPA: ");
        double cgpa = sc.nextDouble();

        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);
    }

    // Q2. Demonstrate implicit and explicit type casting.
    static void Q2() {
        int numInt = 100;
        double numDouble = numInt;
        System.out.println("Implicit Casting (int to double): " + numDouble);

        double price = 99.99;
        int castedPrice = (int) price;
        System.out.println("Explicit Casting (double to int): " + castedPrice);
    }

    // Q3. Calculate area and perimeter of a rectangle.
    static void Q3() {
        System.out.print("Enter length: ");
        double length = sc.nextDouble();
        System.out.print("Enter breadth: ");
        double breadth = sc.nextDouble();

        double area = length * breadth;
        double perimeter = 2 * (length + breadth);

        System.out.println("Area of Rectangle: " + area);
        System.out.println("Perimeter of Rectangle: " + perimeter);
    }

    // Q4. Check if a number is positive, negative, or zero.
    static void Q4() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n > 0) {
            System.out.println(n + " is Positive.");
        } else if (n < 0) {
            System.out.println(n + " is Negative.");
        } else {
            System.out.println("The number is Zero.");
        }
    }

    // Q5. Calculate student grade based on percentage.
    static void Q5() {
        System.out.print("Enter percentage (0-100): ");
        double marks = sc.nextDouble();

        if (marks >= 90) {
            System.out.println("Grade: A+ (Outstanding)");
        } else if (marks >= 75) {
            System.out.println("Grade: A (Very Good)");
        } else if (marks >= 60) {
            System.out.println("Grade: B (Good)");
        } else if (marks >= 40) {
            System.out.println("Grade: C (Pass)");
        } else {
            System.out.println("Grade: F (Fail)");
        }
    }

    // Q6. Find the largest of three numbers using ternary operator.
    static void Q6() {
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int largest = (a > b) ? (a > c ? a : c) : (b > c ? b : c);
        System.out.println("The largest number is: " + largest);
    }

    // Q7. Print month name based on number (1-12) using switch case.
    static void Q7() {
        System.out.print("Enter month number (1-12): ");
        int month = sc.nextInt();

        switch (month) {
            case 1:  System.out.println("January"); break;
            case 2:  System.out.println("February"); break;
            case 3:  System.out.println("March"); break;
            case 4:  System.out.println("April"); break;
            case 5:  System.out.println("May"); break;
            case 6:  System.out.println("June"); break;
            case 7:  System.out.println("July"); break;
            case 8:  System.out.println("August"); break;
            case 9:  System.out.println("September"); break;
            case 10: System.out.println("October"); break;
            case 11: System.out.println("November"); break;
            case 12: System.out.println("December"); break;
            default: System.out.println("Invalid Month Number!");
        }
    }

    // Q8. Create a simple menu-driven calculator using switch case.
    static void Q8() {
        System.out.print("Enter two numbers: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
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
            default:
                System.out.println("Invalid Operator!");
        }
    }

    // Q9. Check whether a given year is a leap year.
    static void Q9() {
        System.out.print("Enter a year: ");
        int year = sc.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }
    }

    // Q10. Check whether a character is a vowel or consonant using switch case.
    static void Q10() {
        System.out.print("Enter a character: ");
        char ch = sc.next().toLowerCase().charAt(0);

        switch (ch) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println(ch + " is a Vowel.");
                break;
            default:
                if (ch >= 'a' && ch <= 'z') {
                    System.out.println(ch + " is a Consonant.");
                } else {
                    System.out.println("Invalid input! Please enter an alphabet letter.");
                }
        }
    }
}
