import java.util.Scanner;

public class day08 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
     
        // Q21();
        // Q22();
        // Q23();
        // Q24();
        // Q25();
        // Q26();
        // Q27();
        // Q28();
        // Q29();
        // Q30();
        // Q31();
        // Q32();
        // Q33();
        // Q34();
        // Q35();
        // Q36();
        // Q37();
        // Q38();
        // Q39();
        // Q40();
        // Q41();
        // Q42();
        // Q43();
        // Q44();
        // Q45();
        // Q46();
        // Q47();
        // Q48();
        // Q49();
        // Q50();
        // Q51();
        // Q52();
        // Q53();
        // Q54();
        Q55();
    }

    // Q21: Character vowel hai ya consonant?
    static void Q21() {
        System.out.print("Enter a character: ");
        char ch = sc.next().toLowerCase().charAt(0);
        if (ch >= 'a' && ch <= 'z') {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                System.out.println("Vowel");
            else
                System.out.println("Consonant");
        } else {
            System.out.println("Not an alphabet");
        }
    }

    // Q22: Height category
    static void Q22() {
        System.out.print("Enter height in cm: ");
        int h = sc.nextInt();
        if (h < 150) System.out.println("Short");
        else if (h <= 180) System.out.println("Average");
        else System.out.println("Tall");
    }

    // Q23: Discount calculator
    static void Q23() {
        System.out.print("Enter purchase amount: ");
        double amount = sc.nextDouble();
        double discount;
        if (amount >= 5000) discount = amount * 0.20;
        else if (amount >= 2000) discount = amount * 0.10;
        else discount = 0;
        System.out.println("Discount: Rs. " + discount);
        System.out.println("Final amount: Rs. " + (amount - discount));
    }

    // Q24: Electricity bill (practice rates)
    static void Q24() {
        System.out.print("Enter electricity units: ");
        int units = sc.nextInt();
        if (units < 0) {
            System.out.println("Invalid units");
            return;
        }
        double bill;
        if (units <= 100) bill = units * 2;
        else if (units <= 200) bill = 100 * 2 + (units - 100) * 3;
        else bill = 100 * 2 + 100 * 3 + (units - 200) * 5;
        System.out.println("Practice bill: Rs. " + bill);
    }

    // Q25: Number range
    static void Q25() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n < 0) System.out.println("Negative number");
        else if (n <= 50) System.out.println("Between 0 and 50");
        else if (n <= 100) System.out.println("Between 51 and 100");
        else System.out.println("Above 100");
    }

    // Q26: Loan eligibility (practice criteria)
    static void Q26() {
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Enter monthly salary: ");
        double salary = sc.nextDouble();
        if (age >= 21 && age <= 60 && salary >= 25000)
            System.out.println("Eligible by practice criteria");
        else
            System.out.println("Not eligible by practice criteria");
    }

    // Q27: Triangle angle validity
    static void Q27() {
        System.out.print("Enter three angles: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        if (a > 0 && b > 0 && c > 0 && a + b + c == 180)
            System.out.println("Valid triangle angles");
        else
            System.out.println("Invalid triangle angles");
    }

    // Q28: Weekday using if-else-if
    static void Q28() {
        System.out.print("Enter day number (1-7): ");
        int d = sc.nextInt();
        if (d == 1) System.out.println("Monday");
        else if (d == 2) System.out.println("Tuesday");
        else if (d == 3) System.out.println("Wednesday");
        else if (d == 4) System.out.println("Thursday");
        else if (d == 5) System.out.println("Friday");
        else if (d == 6) System.out.println("Saturday");
        else if (d == 7) System.out.println("Sunday");
        else System.out.println("Invalid day");
    }

    // Q29: Attendance eligibility
    static void Q29() {
        System.out.print("Enter attendance percentage: ");
        double attendance = sc.nextDouble();
        if (attendance >= 75 && attendance <= 100)
            System.out.println("Eligible for exam");
        else if (attendance >= 0 && attendance < 75)
            System.out.println("Not eligible for exam");
        else
            System.out.println("Invalid percentage");
    }

    // Q30: Student result
    static void Q30() {
        System.out.print("Enter marks (0-100): ");
        int marks = sc.nextInt();
        if (marks < 0 || marks > 100) System.out.println("Invalid marks");
        else if (marks >= 75) System.out.println("Distinction");
        else if (marks >= 60) System.out.println("First class");
        else if (marks >= 35) System.out.println("Pass");
        else System.out.println("Fail");
    }

    // Q31: Check three-digit number
    static void Q31() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if ((n >= 100 && n <= 999) || (n <= -100 && n >= -999))
            System.out.println("Three-digit number");
        else
            System.out.println("Not a three-digit number");
    }

    // Q32: Profit or loss
    static void Q32() {
        System.out.print("Enter cost price: ");
        double cp = sc.nextDouble();
        System.out.print("Enter selling price: ");
        double sp = sc.nextDouble();
        if (sp > cp) System.out.println("Profit: " + (sp - cp));
        else if (cp > sp) System.out.println("Loss: " + (cp - sp));
        else System.out.println("No profit, no loss");
    }

    // Q33: Age group
    static void Q33() {
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        if (age < 0) System.out.println("Invalid age");
        else if (age <= 12) System.out.println("Child");
        else if (age <= 19) System.out.println("Teenager");
        else if (age <= 59) System.out.println("Adult");
        else System.out.println("Senior citizen");
    }

    // Q34: Compare three numbers
    static void Q34() {
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        if (a == b && b == c) System.out.println("All are equal");
        else if (a == b || b == c || a == c) System.out.println("Two numbers are equal");
        else System.out.println("All are different");
    }

    // Q35: Simple tax calculation (practice example, not tax advice)
    static void Q35() {
        System.out.print("Enter annual income: ");
        double income = sc.nextDouble();
        double tax;
        if (income < 0) {
            System.out.println("Invalid income");
            return;
        } else if (income <= 250000) tax = 0;
        else if (income <= 500000) tax = income * 0.05;
        else if (income <= 1000000) tax = income * 0.10;
        else tax = income * 0.20;
        System.out.println("Practice tax amount: Rs. " + tax);
    }

    // Q36: Smallest of three numbers
    static void Q36() {
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        if (a <= b && a <= c) System.out.println("Smallest: " + a);
        else if (b <= a && b <= c) System.out.println("Smallest: " + b);
        else System.out.println("Smallest: " + c);
    }

    // Q37: Even or odd using ternary
    static void Q37() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        String result = (n % 2 == 0) ? "Even" : "Odd";
        System.out.println(result);
    }

    // Q38: Largest of two using ternary
    static void Q38() {
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt(), b = sc.nextInt();
        int largest = (a > b) ? a : b;
        System.out.println("Largest: " + largest);
    }

    // Q39: Pass or fail using ternary
    static void Q39() {
        System.out.print("Enter marks (0-100): ");
        int marks = sc.nextInt();
        String result = (marks >= 35 && marks <= 100) ? "Pass"
                : (marks >= 0 && marks < 35) ? "Fail" : "Invalid marks";
        System.out.println(result);
    }

    // Q40: Menu using switch
    static void Q40() {
        System.out.println("1. Java\\n2. Python\\n3. C++");
        System.out.print("Choose a language: ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1: System.out.println("Java"); break;
            case 2: System.out.println("Python"); break;
            case 3: System.out.println("C++"); break;
            default: System.out.println("Invalid choice");
        }
    }

    // Q41: Weekday using switch
    static void Q41() {
        System.out.print("Enter day number (1-7): ");
        int d = sc.nextInt();
        switch (d) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            case 4: System.out.println("Thursday"); break;
            case 5: System.out.println("Friday"); break;
            case 6: System.out.println("Saturday"); break;
            case 7: System.out.println("Sunday"); break;
            default: System.out.println("Invalid day");
        }
    }

    // Q42: Calculator using switch
    static void Q42() {
        System.out.print("Enter two numbers: ");
        double a = sc.nextDouble(), b = sc.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        char op = sc.next().charAt(0);
        switch (op) {
            case '+': System.out.println(a + b); break;
            case '-': System.out.println(a - b); break;
            case '*': System.out.println(a * b); break;
            case '/':
                if (b != 0) System.out.println(a / b);
                else System.out.println("Cannot divide by zero");
                break;
            default: System.out.println("Invalid operator");
        }
    }

    // Q43: Month name using switch
    static void Q43() {
        System.out.print("Enter month number (1-12): ");
        int m = sc.nextInt();
        switch (m) {
            case 1: System.out.println("January"); break;
            case 2: System.out.println("February"); break;
            case 3: System.out.println("March"); break;
            case 4: System.out.println("April"); break;
            case 5: System.out.println("May"); break;
            case 6: System.out.println("June"); break;
            case 7: System.out.println("July"); break;
            case 8: System.out.println("August"); break;
            case 9: System.out.println("September"); break;
            case 10: System.out.println("October"); break;
            case 11: System.out.println("November"); break;
            case 12: System.out.println("December"); break;
            default: System.out.println("Invalid month");
        }
    }

    // Q44: Grade using switch
    static void Q44() {
        System.out.print("Enter grade (A/B/C/D/F): ");
        char grade = sc.next().toUpperCase().charAt(0);
        switch (grade) {
            case 'A': System.out.println("Excellent"); break;
            case 'B': System.out.println("Very good"); break;
            case 'C': System.out.println("Good"); break;
            case 'D': System.out.println("Needs improvement"); break;
            case 'F': System.out.println("Fail"); break;
            default: System.out.println("Invalid grade");
        }
    }

    // Q45: Drink menu using switch
    static void Q45() {
        System.out.println("1. Water\\n2. Juice\\n3. Milk");
        System.out.print("Choose: ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1: System.out.println("You chose Water"); break;
            case 2: System.out.println("You chose Juice"); break;
            case 3: System.out.println("You chose Milk"); break;
            default: System.out.println("Invalid choice");
        }
    }

    // Q46: Days in month (non-leap year)
    static void Q46() {
        System.out.print("Enter month number (1-12): ");
        int m = sc.nextInt();
        switch (m) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                System.out.println("31 days"); break;
            case 4: case 6: case 9: case 11:
                System.out.println("30 days"); break;
            case 2:
                System.out.println("28 days in a non-leap year"); break;
            default:
                System.out.println("Invalid month");
        }
    }

    // Q47: Positive, negative or zero using ternary
    static void Q47() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        String result = (n > 0) ? "Positive" : (n < 0) ? "Negative" : "Zero";
        System.out.println(result);
    }

    // Q48: Absolute value
    static void Q48() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n < 0) n = -n;
        System.out.println("Absolute value: " + n);
    }

    // Q49: Triangle type using sides
    static void Q49() {
        System.out.print("Enter three sides: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        if (a <= 0 || b <= 0 || c <= 0 ||
                (long) a + b <= c || (long) a + c <= b || (long) b + c <= a) {
            System.out.println("Invalid triangle");
        } else if (a == b && b == c) {
            System.out.println("Equilateral triangle");
        } else if (a == b || b == c || a == c) {
            System.out.println("Isosceles triangle");
        } else {
            System.out.println("Scalene triangle");
        }
    }

    // Q50: Discount calculator
    static void Q50() {
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        double discount = 0;
        if (amount >= 5000) discount = amount * 0.20;
        else if (amount >= 2000) discount = amount * 0.10;
        System.out.println("Discount: Rs. " + discount);
        System.out.println("Final amount: Rs. " + (amount - discount));
    }

    // Q51: Vowel using switch
    static void Q51() {
        System.out.print("Enter a character: ");
        char ch = sc.next().toLowerCase().charAt(0);
        switch (ch) {
            case 'a': case 'e': case 'i': case 'o': case 'u':
                System.out.println("Vowel"); break;
            default:
                if (ch >= 'a' && ch <= 'z') System.out.println("Consonant");
                else System.out.println("Not an alphabet");
        }
    }

    // Q52: Power calculation using loop
    static void Q52() {
        System.out.print("Enter base: ");
        int base = sc.nextInt();
        System.out.print("Enter non-negative exponent: ");
        int exponent = sc.nextInt();
        if (exponent < 0) {
            System.out.println("Please enter a non-negative exponent");
            return;
        }
        long result = 1;
        for (int i = 1; i <= exponent; i++) result *= base;
        System.out.println("Answer: " + result);
    }

    // Q53: Check multiple of 10
    static void Q53() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n % 10 == 0) System.out.println("Multiple of 10");
        else System.out.println("Not a multiple of 10");
    }

    // Q54: Simple interest
    static void Q54() {
        System.out.print("Enter principal: ");
        double principal = sc.nextDouble();
        System.out.print("Enter annual rate (%): ");
        double rate = sc.nextDouble();
        System.out.print("Enter time in years: ");
        double time = sc.nextDouble();
        if (principal >= 0 && rate >= 0 && time >= 0) {
            double interest = principal * rate * time / 100;
            System.out.println("Simple interest: " + interest);
            System.out.println("Total amount: " + (principal + interest));
        } else {
            System.out.println("Invalid input");
        }
    }

    // Q55: Nested-if eligibility
    static void Q55() {
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();
        if (age >= 18) {
            if (marks >= 60 && marks <= 100)
                System.out.println("Eligible");
            else
                System.out.println("Marks criteria not met");
        } else {
            System.out.println("Age criteria not met");
        }
    }
}
