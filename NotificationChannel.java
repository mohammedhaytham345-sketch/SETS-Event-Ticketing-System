/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package notification;

/**
 *
 * @author dream
 */
import model.Customer;

public interface NotificationChannel {
    void send(Customer recipient, String message);
}
