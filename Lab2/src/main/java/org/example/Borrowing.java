package org.example;

import java.sql.Date;

public class Borrowing {
    private int borrowingId;
    private int memberId;
    private int bookId;


    public Borrowing() {
    }

    public Borrowing(int borrowingId, int memberId, int bookId) {
        this.borrowingId = borrowingId;
        this.memberId = memberId;
        this.bookId = bookId;

    }

    // Getters and Setters
    public int getBorrowingId() {
        return borrowingId;
    }

    public void setBorrowingId(int borrowingId) {
        this.borrowingId = borrowingId;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

}