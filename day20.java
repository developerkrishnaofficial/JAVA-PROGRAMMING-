import java.util.Scanner;

public class day20 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        Q5();

    }

    // Q1. Print Star Pyramid pattern using nested loops.
    static void Q1() {
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        for (int line = 1; line <= n; line++) {
            for (int star = 1; star <= line; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Q2. Print Inverted Star pattern (e.g., ****, ***, **, *).
    static void Q2() {
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        for (int line = 1; line <= n; line++) {
            for (int star = 1; star <= n - line + 1; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // Q3. Print Half Pyramid number pattern (e.g., 1, 12, 123, 1234).
    static void Q3() {
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        for (int line = 1; line <= n; line++) {
            for (int no = 1; no <= line; no++) {
                System.out.print(no);
            }
            System.out.println();
        }
    }

    // Q4. Print Inverted Number Pyramid pattern (e.g., 1234, 123, 12, 1).
    static void Q4() {
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        for (int line = 1; line <= n; line++) {
            for (int no = 1; no <= n - line + 1; no++) {
                System.out.print(no);
            }
            System.out.println();
        }
    }

    // Q5. Print Character pattern sequentially (e.g., A, BC, DEF, GHIJ).
    static void Q5() {
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();
        char ch = 'A';
        for (int line = 1; line <= n; line++) {
            for (int chars = 1; chars <= line; chars++) {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}
