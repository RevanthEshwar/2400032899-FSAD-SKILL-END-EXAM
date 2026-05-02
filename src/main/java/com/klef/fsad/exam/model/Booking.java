package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.util.Date;

@Entity
public class Booking 
{
    @Id
    private int bookingId;  // MUST be manually entered

    private String name;
    private Date date;
    private String status;
    private String details;

    // Constructors
    public Booking() {}

    public Booking(int bookingId, String name, Date date, String status, String details) {
        this.bookingId = bookingId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.details = details;
    }

    // Getters & Setters
    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }
}