package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BorrowingDAO {
    private final Connection conn;

    public BorrowingDAO(Connection conn) {
        this.conn = conn;
    }


    public void borrowBook(int member_id, String book_name) throws SQLException {
        String sql = "INSERT INTO borrowing (member_id, book_name) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, member_id);
            stmt.setString(2, book_name);
            stmt.executeUpdate();
        }
        System.out.println("Book borrowed successfully!");
    }


    public void returnBook(int member_id, String book_name) throws SQLException {
        String sql = "DELETE FROM borrowing WHERE member_id = ? AND book_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, member_id);
            stmt.setString(2, book_name);
            int rows = stmt.executeUpdate();
            if (rows > 0)
                System.out.println(" Book returned successfully!");
            else
                System.out.println(" No record found for this borrow!");
        }
    }


    public List<String> listBorrowedBooks() throws SQLException {
        String sql = """
            SELECT m.name AS member_name, b.title AS book_title
            FROM borrowing br
            JOIN member m ON br.member_id = m.member_id
            JOIN book b ON br.book_id = b.book_id
        """;

        List<String> borrowed = new ArrayList<>();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                borrowed.add(rs.getString("member_name") + " → " + rs.getString("book_title"));
            }
        }
        return borrowed;
    }
}
