package Usecasejava;
public class SmartPay implements Billable {
    @Override
    public double calculateTotal(int units) {
        double total;
        if (units <= 100) {
            total = units * 1;
        } else if (units <= 300) {
            total = (100 * 1) + (units - 100) * 2;
        } else {
            total = (100 * 1) + (200 * 2) + (units - 300) * 5;
        }
        return total;
    }
}