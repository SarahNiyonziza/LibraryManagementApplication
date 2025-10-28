package org.example;

import java.sql.*;

public class BookDAO {
    private final Connection conn;

    public BookDAO(Connection conn) {
        this.conn = conn;
    }


    public void addBook(Book book) throws SQLException {
        String sql = "INSERT INTO book (title, author) VALUES (?, ?) RETURNING book_id";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                book.setBookId(rs.getInt("book_id"));
            }
        }
        System.out.println("Book added successfully!");
    }


    public void updateBook(Book book) throws SQLException {
        String sql = "UPDATE book SET title = ?, author = ? WHERE book_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setInt(3, book.getBookId());

            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("Book with ID " + book.getBookId() + " updated successfully!");
            } else {
                System.out.println("No book found with ID " + book.getBookId() + ".");
            }
        }
    }
}
