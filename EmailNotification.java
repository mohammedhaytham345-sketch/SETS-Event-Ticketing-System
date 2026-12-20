/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package notification;

/**
 *
 * @author dream
 */
import model.Customer;

public class EmailNotification implements NotificationChannel {
    @Override
    public void send(Customer recipient, String message) {
        System.out.println("[EMAIL to " + recipient.getEmail() + "] " + message);
    }
}
