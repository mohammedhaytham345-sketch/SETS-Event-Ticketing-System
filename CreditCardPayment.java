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

public class CreditCardPayment implements Payable, Refundable {
    private final String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        if (cardNumber == null || !cardNumber.matches("[0-9]{16}")) {
            return false;
        }
        System.out.println(String.format(Locale.US, "Credit card charged: %.2f", amount));
        return true;
    }

    @Override
    public void refund(double amount) {
        System.out.println(String.format(Locale.US, "Refunded to credit card: %.2f", amount));
    }
}