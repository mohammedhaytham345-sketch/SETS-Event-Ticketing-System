/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author dream
 */
public class Concert extends Event {
    private String artist;
    private double stageFee;

    public Concert(String eventCode, String title, double basePrice, String artist, double stageFee) {
        super(eventCode, title, basePrice);
        setArtist(artist);
        setStageFee(stageFee);
    }

    public final void setArtist(String artist) {
        this.artist = checkText(artist, "Artist");
    }

    public final void setStageFee(double stageFee) {
        this.stageFee = checkPrice(stageFee, "Stage fee");
    }

    public String getArtist() { return artist; }
    public double getStageFee() { return stageFee; }

    @Override
    public double calculateTicketPrice() {
        return getBasePrice() + stageFee;
    }
}

