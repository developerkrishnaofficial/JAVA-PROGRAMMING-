import java.util.Scanner;

public class day16 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Q1();
        // Q2();
        // Q3();
        // Q4();
        Q5();

    }

    // Q1. Calculate e-commerce shipping fee based on purchase amount using if-else.
    static void Q1() {
        System.out.print("Enter total cart amount (₹): ");
        double amount = sc.nextDouble();

        if (amount >= 500) {
            System.out.println("Congratulations! Free Shipping applied. Total bill: ₹" + amount);
        } else {
            System.out.println("Shipping fee of ₹50 applied. Total bill: ₹" + (amount + 50));
        }
    }

    // Q2. Select movie ticket type and show ticket price using switch case.
    static void Q2() {
        System.out.println("Select Ticket Type:");
        System.out.println("1. Standard (₹200)");
        System.out.println("2. Premium (₹350)");
        System.out.println("3. IMAX (₹500)");
        System.out.print("Enter your choice (1-3): ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Standard Ticket booked. Please pay ₹200.");
                break;
            case 2:
                System.out.println("Premium Ticket booked. Please pay ₹350.");
                break;
            case 3:
                System.out.println("IMAX Ticket booked. Please pay ₹500.");
                break;
            default:
                System.out.println("Invalid choice! Booking failed.");
        }
    }

    // Q3. Calculate total bill for 5 items in a shopping cart using a for loop.
    static void Q3() {
        double totalBill = 0;
        System.out.println("Enter prices for 5 items in your cart:");
        for (int i = 1; i <= 5; i++) {
            System.out.print("Price of item " + i + ": ₹");
            double price = sc.nextDouble();
            totalBill += price;
        }
        System.out.println("Total Shopping Cart Bill: ₹" + totalBill);
    }

    // Q4. Simulate ATM cash withdrawal loop until balance runs out or user exits.
    static void Q4() {
        double balance = 10000; // Initial balance
        int choice;

        while (balance > 0) {
            System.out.println("\nCurrent Balance: ₹" + balance);
            System.out.print("Enter amount to withdraw (Enter 0 to exit): ₹");
            double amount = sc.nextDouble();

            if (amount == 0) {
                System.out.println("Exiting ATM. Thank you!");
                break;
            }

            if (amount > balance) {
                System.out.println("Insufficient balance! Try a lower amount.");
            } else {
                balance -= amount;
                System.out.println("Withdrawal successful! Remaining balance: ₹" + balance);
            }
        }
    }

    // Q5. Restaurant food ordering menu system using a do-while loop.
    static void Q5() {
        int choice;
        double totalOrderAmount = 0;

        do {
            System.out.println("\n--- Restaurant Menu ---");
            System.out.println("1. Burger (₹150)");
            System.out.println("2. Pizza (₹300)");
            System.out.println("3. Cold Drink (₹60)");
            System.out.println("4. Checkout & Print Bill");
            System.out.print("Select item to add (1-4): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    totalOrderAmount += 150;
                    System.out.println("Burger added to cart.");
                    break;
                case 2:
                    totalOrderAmount += 300;
                    System.out.println("Pizza added to cart.");
                    break;
                case 3:
                    totalOrderAmount += 60;
                    System.out.println("Cold Drink added to cart.");
                    break;
                case 4:
                    System.out.println("Checkout selected.");
                    break;
                default:
                    System.out.println("Invalid option! Choose between 1 and 4.");
            }
        } while (choice != 4);

        System.out.println("Final Bill Amount to Pay: ₹" + totalOrderAmount + ". Enjoy your meal!");
    }
}
