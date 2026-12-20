/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package refund;

/**
 *
 * @author dream
 */
public class FullRefundPolicy implements RefundPolicy {
    @Override
    public double calculateRefund(double amountPaid) {
        return amountPaid;
    }
}