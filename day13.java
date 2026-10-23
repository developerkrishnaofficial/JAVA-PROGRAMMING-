import java.util.Scanner;

public class day13{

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

    // Q1. Print a line of stars of given length (e.g., "*****") using String repeat.
    static void Q1() {
        System.out.print("Enter number of stars: ");
        int n = sc.nextInt();
        System.out.println("*".repeat(n));
    }

    // Q2. Print a solid square block of stars (e.g., 4x4) using single loop and repeat.
    static void Q2() {
        System.out.print("Enter size of square: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.println("* ".repeat(n));
        }
    }

    // Q3. Print an increasing triangle pattern using single loop (e.g., *, **, ***).
    static void Q3() {
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.println("* ".repeat(i));
        }
    }

    // Q4. Print a decreasing triangle pattern (e.g., ***, **, *).
    static void Q4() {
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        for (int i = n; i >= 1; i--) {
            System.out.println("* ".repeat(i));
        }
    }

    // Q5. Print number sequence rows (e.g., 1, 12, 123, 1234).
    static void Q5() {
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        String str = "";
        for (int i = 1; i <= n; i++) {
            str += i + " ";
            System.out.println(str);
        }
    }

    // Q6. Print repeated digit rows (e.g., 1, 22, 333, 4444).
    static void Q6() {
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.println((i + " ").repeat(i));
        }
    }

    // Q7. Print continuous increasing numbers in a single line up to N.
    static void Q7() {
        System.out.print("Enter limit N: ");
        int n = sc.nextInt();
        String line = "";
        for (int i = 1; i <= n; i++) {
            line += i + " ";
        }
        System.out.println(line);
    }

    // Q8. Print alternate symbols line pattern (e.g., + - + - + -).
    static void Q8() {
        System.out.print("Enter length: ");
        int n = sc.nextInt();
        String pattern = "";
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 1) {
                pattern += "+ ";
            } else {
                pattern += "- ";
            }
        }
        System.out.println(pattern);
    }

    // Q9. Print alphabet sequence line (e.g., A B C D E).
    static void Q9() {
        System.out.print("Enter number of letters (max 26): ");
        int n = sc.nextInt();
        char ch = 'A';
        String alphaStr = "";
        for (int i = 1; i <= n; i++) {
            alphaStr += ch + " ";
            ch++;
        }
        System.out.println(alphaStr);
    }

    // Q10. Print a decorative border line of hashes and dashes (e.g., #-#-#-#-).
    static void Q10() {
        System.out.print("Enter border length: ");
        int n = sc.nextInt();
        String border = "";
        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                border += "#";
            } else {
                border += "-";
            }
        }
        System.out.println(border);
    }
}
