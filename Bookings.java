/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author dream
 */
import discount.DiscountStrategy;
import discount.NoDiscount;
import java.util.ArrayList;

public class Bookings {
    private final String id;
    private final Customer customer;
    private final ArrayList<BookingItem> items = new ArrayList<>();
    private DiscountStrategy discount = new NoDiscount();
    private boolean paid;
    private boolean cancelled;
    private double amountPaid;

    public Bookings(String id, Customer customer) {
        this.id = id;
        this.customer = customer;
    }

    public void addItem(BookingItem item) {
        ensureCanBePaid();
        items.add(item);
    }

    public void setDiscount(DiscountStrategy discount) {
        ensureCanBePaid();
        this.discount = discount;
    }

    public double calculateOriginalTotal() {
        double total = 0;
        for (BookingItem item : items) {
            total += item.calculateSubtotal();
        }
        return total;
    }

    public double calculateTotal() {
        return discount.apply(calculateOriginalTotal());
    }

    public void ensureCanBePaid() {
        if (paid) {
            throw new IllegalStateException("Booking " + id + " is already paid");
        }
    }

    public void ensureCanBeCancelled() {
        if (!paid) {
            throw new IllegalStateException("Booking " + id + " is not paid");
        }
        if (cancelled) {
            throw new IllegalStateException("Booking " + id + " is already cancelled");
        }
    }

    public void markPaid(double amount) {
        ensureCanBePaid();
        paid = true;
        amountPaid = amount;
    }

    public void markCancelled() {
        ensureCanBeCancelled();
        cancelled = true;
    }

    public String getId() { return id; }
    public Customer getCustomer() { return customer; }
    public boolean isPaid() { return paid; }
    public boolean isCancelled() { return cancelled; }
    public double getAmountPaid() { return amountPaid; }
}
