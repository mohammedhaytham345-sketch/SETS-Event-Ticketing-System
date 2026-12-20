/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

/**
 *
 * @author dream
 */
import exception.BookingNotFoundException;
import java.util.ArrayList;
import model.Booking;

public class InMemoryBookingRepository implements BookingRepository {
    private final ArrayList<Booking> bookings = new ArrayList<>();

    @Override
    public void save(Booking booking) {
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getId().equals(booking.getId())) {
                bookings.set(i, booking);
                return;
            }
        }
        bookings.add(booking);
    }

    @Override
    public Booking findById(String id) {
        for (Booking b : bookings) {
            if (b.getId().equals(id)) {
                return b;
            }
        }
        throw new BookingNotFoundException("Booking not found: " + id);
    }

    @Override
    public ArrayList<Booking> findAll() {
        return new ArrayList<>(bookings);
    }
}
