package com.klu.rentalservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Rental {

    @Id
    private int id;

    private int bookId;
    private String studentName;
    private String issueDate;
    private String returnDate;

    public Rental() {
    }

    public Rental(int id, int bookId, String studentName,
                   String issueDate, String returnDate) {
        this.id = id;
        this.bookId = bookId;
        this.studentName = studentName;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(String issueDate) {
        this.issueDate = issueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }
}