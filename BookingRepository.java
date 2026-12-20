/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repository;

/**
 *
 * @author dream
 */
import java.util.ArrayList;
import model.Booking;

public interface BookingRepository {
    void save(Booking booking);
    Booking findById(String id);
    ArrayList<Booking> findAll();
}
