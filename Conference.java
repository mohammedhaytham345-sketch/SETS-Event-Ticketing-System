/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author dream
 */
public class Conference extends Event {
    private int days;
    private double mealFeePerDay;

    public Conference(String eventCode, String title, double basePrice, int days, double mealFeePerDay) {
        super(eventCode, title, basePrice);
        setDays(days);
        setMealFeePerDay(mealFeePerDay);
    }

    public final void setDays(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Days must be positive");
        }
        this.days = days;
    }

    public final void setMealFeePerDay(double mealFeePerDay) {
        this.mealFeePerDay = checkPrice(mealFeePerDay, "Meal fee");
    }

    public int getDays() { return days; }
    public double getMealFeePerDay() { 
        return mealFeePerDay; 
    }

    @Override
    public double calculateTicketPrice() {
        return getBasePrice() + days * mealFeePerDay;
    }
}

