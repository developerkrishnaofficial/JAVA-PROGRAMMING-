import java.util.Scanner;

public class day26 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Q1();
    }

    // Q1. Check if a number is a Spy Number 
    // (A number is a spy number if the sum of its digits equals the product of its digits, e.g., 1124 -> 1+1+2+4 = 8, 1*1*2*4 = 8).
    static void Q1() {
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();
        
        int sum = 0;
        int product = 1;
        int temp = n;

        while (temp > 0) {
            int digit = temp % 10;
            sum += digit;
            product *= digit;
            temp /= 10;
        }

        if (sum == product) {
            System.out.println(n + " is a Spy Number! (Sum = " + sum + ", Product = " + product + ")");
        } else {
            System.out.println(n + " is NOT a Spy Number. (Sum = " + sum + ", Product = " + product + ")");
        }
    }
}
