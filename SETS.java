/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sets;

/**
 *
 * @author dream
 */
import discount.PercentageDiscount;
import exception.PaymentFailedException;
import java.util.Locale;
import model.Booking;
import model.Concert;
import model.Customer;
import model.Event;
import model.EventCatalog;
import notification.EmailNotification;
import notification.SmsNotification;
import payment.CreditCardPayment;
import payment.WalletPayment;
import refund.FullRefundPolicy;
import refund.HalfRefundPolicy;
import repository.InMemoryBookingRepository;
import service.BookingService;

public class SETS {
    public static void main(String[] args) {
        EventCatalog catalog = new EventCatalog();
        catalog.addEvent(new Concert("CNC-01", "Summer Concert", 400.00, "Amr Diab", 100.00));
        Event concert = catalog.findByCode("CNC-01");
        Customer customer = new Customer("Ahmed Ali", "ahmed@example.com", "01000000000");
        print("Ticket price: %.2f", concert.calculateTicketPrice());

        System.out.println("Test 1: Normal bookinل");
        BookingService service1 = new BookingService(new InMemoryBookingRepository(),
                new FullRefundPolicy(), new EmailNotification());
        CreditCardPayment card = new CreditCardPayment("1234567812345678");

        Booking b1 = service1.createBooking(customer);
        service1.addItem(b1.getId(), concert, 2);
        service1.applyDiscount(b1.getId(), new PercentageDiscount(10));
        print("Original total: %.2f", b1.calculateOriginalTotal());
        print("Total after discount: %.2f", b1.calculateTotal());
        service1.checkout(b1.getId(), card);
        System.out.println("Paid: " + b1.isPaid());
        service1.cancel(b1.getId(), card);
        System.out.println("Cancelled: " + b1.isCancelled());
        try {
            service1.cancel(b1.getId(), card);
        } catch (IllegalStateException e) {
            System.out.println("IllegalStateException: " + e.getMessage());
        }

        System.out.println("\n===== Test 2: Swap test =====");
        BookingService service2 = new BookingService(new InMemoryBookingRepository(),
                new HalfRefundPolicy(), new SmsNotification());
        WalletPayment wallet = new WalletPayment(2000.00);

        Booking b2 = service2.createBooking(customer);
        service2.addItem(b2.getId(), concert, 2);
        service2.applyDiscount(b2.getId(), new PercentageDiscount(10));
        print("Original total: %.2f", b2.calculateOriginalTotal());
        print("Total after discount: %.2f", b2.calculateTotal());
        service2.checkout(b2.getId(), wallet);
        System.out.println("Paid: " + b2.isPaid());
        service2.cancel(b2.getId(), wallet);
        System.out.println("Cancelled: " + b2.isCancelled());
        print("Wallet balance: %.2f", wallet.getBalance());
        try {
            service2.cancel(b2.getId(), wallet);
        } catch (IllegalStateException e) {
            System.out.println("IllegalStateException: " + e.getMessage());
        }

        System.out.println("Test 3: Failed payment");
        BookingService service3 = new BookingService(new InMemoryBookingRepository(),
                new FullRefundPolicy(), new EmailNotification());
        WalletPayment poorWallet = new WalletPayment(100.00);

        Booking b3 = service3.createBooking(customer);
        service3.addItem(b3.getId(), concert, 2);
        service3.applyDiscount(b3.getId(), new PercentageDiscount(10));
        try {
            service3.checkout(b3.getId(), poorWallet);
        } catch (PaymentFailedException e) {
            System.out.println("PaymentFailedException: " + e.getMessage());
        }
        System.out.println("Paid: " + b3.isPaid());
    }

    private static void print(String text, double value) {
        System.out.println(String.format(Locale.US, text, value));
    }
}
