/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package discount;

/**
 *
 * @author dream
 */
public class NoDiscount implements DiscountStrategy {
    @Override
    public double apply(double originalTotal) {
        return originalTotal;
    }
}

