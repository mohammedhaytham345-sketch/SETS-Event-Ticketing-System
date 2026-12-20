/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author dream
 */
public abstract class Event {
  private  final  String eventCode;
    private final String title;
   private final double basePrice;

    public Event(String eventCode, String title, double basePrice) {
        this.eventCode = checkText(eventCode, "Event code");
        this.title = checkText(title, "Title");
        this.basePrice = checkPrice(basePrice, "Base price");
    }

    public abstract double calculateTicketPrice();
  protected static String checkText(String value, String name) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(name + " cannot be empty");
        }
        return value;
    }

    protected static double checkPrice(double value, String name) {
        if (value < 0) {
            throw new IllegalArgumentException(name + " not negative");
        }
        return value;
    }
    public String getEventCode() { 
        return eventCode; 
    }
    public String getTitle() { 
        return title; 
    }
    public double getBasePrice() { 
        return basePrice; 
    }
}

