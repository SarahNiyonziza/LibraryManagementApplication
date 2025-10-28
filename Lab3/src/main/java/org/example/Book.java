package org.example;

public class Book {
    private int book_id;
    private String title;
    private String author;

    public Book() {}

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public int getBookId() {
        return book_id;
    }
    public void setBookId(int bookId) {
        this.book_id = bookId;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
}
