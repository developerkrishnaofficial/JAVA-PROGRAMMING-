import java.util.Scanner;

public class day21 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        Q5();

    }

    // Q1. Reverse a given number using a while loop.
    static void Q1() {
        System.out.print("Enter a number to reverse: ");
        int n = sc.nextInt();
        int rev = 0;

        while (n != 0) {
            int rem = n % 10;
            rev = rev * 10 + rem;
            n /= 10;
        }

        System.out.println("Reversed number: " + rev);
    }

    // Q2. Find the second largest element in an array.
    static void Q2() {
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("No second largest element found.");
        } else {
            System.out.println("Second largest element: " + secondLargest);
        }
    }

    // Q3. Print a hollow rectangle star pattern using nested loops.
    static void Q3() {
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                if (i == 1 || i == rows || j == 1 || j == cols) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    // Q4. Check if a given number is a palindrome number.
    static void Q4() {
        System.out.print("Enter a number to check palindrome: ");
        int n = sc.nextInt();
        int original = n;
        int rev = 0;

        while (n > 0) {
            int rem = n % 10;
            rev = rev * 10 + rem;
            n /= 10;
        }

        if (original == rev) {
            System.out.println(original + " is a Palindrome number.");
        } else {
            System.out.println(original + " is not a Palindrome number.");
        }
    }

    // Q5. Find the sum of primary diagonal elements in a square matrix.
    static void Q5() {
        System.out.print("Enter size of square matrix (N x N): ");
        int n = sc.nextInt();
        int[][] matrix = new int[n][n];

        System.out.println("Enter matrix elements:");
        int diagonalSum = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
                if (i == j) {
                    diagonalSum += matrix[i][j];
                }
            }
        }

        System.out.println("Sum of primary diagonal elements: " + diagonalSum);
    }
}
