/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author dream
 */
public class BookingItems {
    private final Event event;
    private final int quantity;

    public BookingItems(Event event, int quantity) {
        if (event == null || quantity <= 0) {
            throw new IllegalArgumentException("Event is required and quantity must be positive");
        }
        this.event = event;
        this.quantity = quantity;
    }

    public double calculateSubtotal() {
        return event.calculateTicketPrice() * quantity;
    }

    public Event getEvent() { return event; }
    public int getQuantity() { return quantity; }
}
