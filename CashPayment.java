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

public class CashPayment implements Payable {
    @Override
    public boolean pay(double amount) {
        System.out.println(String.format(Locale.US, "Cash received: %.2f", amount));
        return true;
    }
}
