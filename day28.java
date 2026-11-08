import java.util.Scanner;

public class day28 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        Q2();

    }

    // Q1. Check if a number is an Automorphic Number 
    // (A number whose square ends with the number itself, e.g., 5 -> 5^2 = 25, 25 -> 25^2 = 625).
    static void Q1() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int square = n * n;
        
        int temp = n;
        int digits = 0;
        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        int mod = (int) Math.pow(10, digits);
        if (square % mod == n) {
            System.out.println(n + " is an Automorphic Number. (Square = " + square + ")");
        } else {
            System.out.println(n + " is NOT an Automorphic Number. (Square = " + square + ")");
        }
    }

    // Q2. Count the frequency of a specific digit in a given number using a loop.
    static void Q2() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.print("Enter the digit to search (0-9): ");
        int target = sc.nextInt();

        int count = 0;
        int temp = n;

        if (temp == 0 && target == 0) {
            count = 1;
        } else {
            while (temp > 0) {
                int lastDigit = temp % 10;
                if (lastDigit == target) {
                    count++;
                }
                temp /= 10;
            }
        }

        System.out.println("Digit " + target + " appears " + count + " time(s) in " + n + ".");
    }
}
