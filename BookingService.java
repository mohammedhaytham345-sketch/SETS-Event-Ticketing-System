/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author dream
 */
import discount.DiscountStrategy;
import exception.PaymentFailedException;
import java.util.Locale;
import model.Booking;
import model.BookingItem;
import model.Customer;
import model.Event;
import notification.NotificationChannel;
import payment.Payable;
import payment.Refundable;
import refund.RefundPolicy;
import repository.BookingRepository;

public class BookingService {
    private final BookingRepository repository;
    private final RefundPolicy refundPolicy;
    private final NotificationChannel channel;
    private int counter = 0;

    public BookingService(BookingRepository repository, RefundPolicy refundPolicy,
            NotificationChannel channel) {
        this.repository = repository;
        this.refundPolicy = refundPolicy;
        this.channel = channel;
    }

    public Booking createBooking(Customer customer) {
        counter++;
        Booking booking = new Booking("B" + counter, customer);
        repository.save(booking);
        return booking;
    }

    public void addItem(String bookingId, Event event, int quantity) {
        Booking booking = repository.findById(bookingId);
        booking.addItem(new BookingItem(event, quantity));
        repository.save(booking);
    }

    public void applyDiscount(String bookingId, DiscountStrategy discount) {
        Booking booking = repository.findById(bookingId);
        booking.setDiscount(discount);
        repository.save(booking);
    }

    public double checkout(String bookingId, Payable payment) {
        Booking booking = repository.findById(bookingId);
        booking.ensureCanBePaid();
        double total = booking.calculateTotal();
        if (!payment.pay(total)) {
            throw new PaymentFailedException("Payment declined for booking " + bookingId);
        }
        booking.markPaid(total);
        repository.save(booking);
        channel.send(booking.getCustomer(), String.format(Locale.US,
                "Booking %s is paid. Total: %.2f", bookingId, total));
        return total;
    }

    public void cancel(String bookingId, Refundable payment) {
        Booking booking = repository.findById(bookingId);
        booking.ensureCanBeCancelled();
        double amount = refundPolicy.calculateRefund(booking.getAmountPaid());
        payment.refund(amount);
        booking.markCancelled();
        repository.save(booking);
        channel.send(booking.getCustomer(), String.format(Locale.US,
                "Booking %s is cancelled. Refund: %.2f", bookingId, amount));
    }
}