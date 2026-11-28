package com.klu.fineservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Fine {

    @Id
    private int id;

    private int rentalId;
    private String studentName;
    private double amount;
    private boolean paid;

    public Fine() {
    }

    public Fine(int id, int rentalId, String studentName,
                double amount, boolean paid) {
        this.id = id;
        this.rentalId = rentalId;
        this.studentName = studentName;
        this.amount = amount;
        this.paid = paid;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRentalId() {
        return rentalId;
    }

    public void setRentalId(int rentalId) {
        this.rentalId = rentalId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }
}