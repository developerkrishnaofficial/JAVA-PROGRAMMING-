import java.util.Scanner;

public class day31 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        Q5();

    }

    // Helper method to convert Binary to Decimal
    static int binaryToDecimal(int binNum) {
        int pow = 0;
        int decNum = 0;
        while (binNum > 0) {
            int lastDigit = binNum % 10;
            decNum = decNum + (lastDigit * (int) Math.pow(2, pow));
            pow++;
            binNum = binNum / 10;
        }
        return decNum;
    }

    // Q1. Convert a Binary number to Decimal using a function.
    static void Q1() {
        System.out.print("Enter a binary number (e.g., 1011): ");
        int bin = sc.nextInt();
        int decimal = binaryToDecimal(bin);
        System.out.println("Decimal equivalent of " + bin + " = " + decimal);
    }

    // Helper method to convert Decimal to Binary
    static int decimalToBinary(int n) {
        int pow = 0;
        int binNum = 0;
        while (n > 0) {
            int rem = n % 2;
            binNum = binNum + (rem * (int) Math.pow(10, pow));
            pow++;
            n = n / 2;
        }
        return binNum;
    }

    // Q2. Convert a Decimal number to Binary using a function.
    static void Q2() {
        System.out.print("Enter a decimal number (e.g., 7): ");
        int dec = sc.nextInt();
        int binary = decimalToBinary(dec);
        System.out.println("Binary equivalent of " + dec + " = " + binary);
    }

    // Q3. Take a binary number from user, convert it to decimal, add 5 to it, and print the result.
    static void Q3() {
        System.out.print("Enter a binary number: ");
        int bin = sc.nextInt();
        int dec = binaryToDecimal(bin);
        int result = dec + 5;
        System.out.println("Decimal value: " + dec);
        System.out.println("After adding 5 -> Result: " + result);
    }

    // Q4. Take a decimal number, convert to binary, and count how many '1's are in its binary representation.
    static void Q4() {
        System.out.print("Enter a decimal number: ");
        int dec = sc.nextInt();
        int bin = decimalToBinary(dec);
        
        int countOnes = 0;
        int temp = bin;
        while (temp > 0) {
            int digit = temp % 10;
            if (digit == 1) {
                countOnes++;
            }
            temp /= 10;
        }

        System.out.println("Binary representation: " + bin);
        System.out.println("Total '1's in binary form = " + countOnes);
    }

    // Q5. Menu-driven Number System Converter (Binary to Decimal or Decimal to Binary).
    static void Q5() {
        int choice;
        do {
            System.out.println("\n--- Number System Converter Menu ---");
            System.out.println("1. Binary to Decimal");
            System.out.println("2. Decimal to Binary");
            System.out.println("3. Exit");
            System.out.print("Enter your choice (1-3): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter binary number: ");
                    int bNum = sc.nextInt();
                    System.out.println("Decimal = " + binaryToDecimal(bNum));
                    break;
                case 2:
                    System.out.print("Enter decimal number: ");
                    int dNum = sc.nextInt();
                    System.out.println("Binary = " + decimalToBinary(dNum));
                    break;
                case 3:
                    System.out.println("Exiting converter. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 3);
    }
}
