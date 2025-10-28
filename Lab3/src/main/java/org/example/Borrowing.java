package org.example;

public class Borrowing {
    private int borrowingId;
    private int member_id;
    private String book_name;

    public Borrowing() {}

    public Borrowing(int member_id, String book_name) {
        this.member_id = member_id;
        this.book_name = book_name;
    }

    public int getBorrowingId() {
        return borrowingId;
    }

    public void setBorrowingId(int borrowingId) {
        this.borrowingId = borrowingId;
    }

    public int getMemberId() {
        return member_id;
    }

    public void setMemberId(int memberId) {
        this.member_id = memberId;
    }

    public String getBookName() {
        return book_name;
    }

    public void setBook_name(String book_name) {
        this.book_name = book_name;
    }

    @Override
    public String toString() {
        return "Borrowing{" +
                "borrowingId=" + borrowingId +
                ", memberId=" + member_id +
                ", bookId=" + book_name +
                '}';
    }
}
