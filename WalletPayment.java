/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package payment;

/**
 *
 * @author dream
 */
import java.util.Locale;

public class WalletPayment implements Payable, Refundable {
    private double balance;

    public WalletPayment(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.balance = balance;
    }

    @Override
    public boolean pay(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        System.out.println(String.format(Locale.US, "Paid from wallet: %.2f", amount));
        return true;
    }

    @Override
    public void refund(double amount) {
        balance += amount;
        System.out.println(String.format(Locale.US, "Refunded to wallet: %.2f", amount));
    }

    public double getBalance() { return balance; }
}
