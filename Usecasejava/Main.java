package Usecasejava;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SmartPay bill = new SmartPay();
        while (true) {
            System.out.print("\nEnter Customer Name (or Exit): ");
            String name = sc.next();
            if (name.equalsIgnoreCase("Exit")) {
                break;
            }
            System.out.print("Previous Meter Reading: ");
            int prev = sc.nextInt();
            System.out.print("Current Meter Reading: ");
            int curr = sc.nextInt();
            if (curr < prev) {
                System.out.println("Error: Invalid reading!");
                continue;
            }
            int units = curr - prev;
            double amount = bill.calculateTotal(units);
            double tax = amount * 0.10;
            double total = amount + tax;
            System.out.println("\n Recipt");
            System.out.println("Customer: " + name);
            System.out.println("Units: " + units);
            System.out.println("Amount: " + amount);
            System.out.println("Tax: " + tax);
            System.out.println("Total: " + total);
        }
        sc.close();
        System.out.println("Thank you");
    }
}