package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BorrowingDAO {
    private final Connection conn;

    public BorrowingDAO(Connection conn) {
        this.conn = conn;
    }

    // ✅ Step 3: Add a new borrowing record
    public void addBorrowing(int memberId, String bookName) throws SQLException {
        String sql = "INSERT INTO borrowing (book_name, m_id) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, bookName);
            stmt.setInt(2, memberId);
            stmt.executeUpdate();
        }
    }

    // ✅ Get all books borrowed by a member
    public List<String> getBorrowedBooksByMember(int memberId) throws SQLException {
        String sql = """
            SELECT b.book_id, b.title, b.author
            FROM borrowing br
            JOIN book b ON br.book_name = b.title
            WHERE br.m_id = ?
            """;

        List<String> titles = new ArrayList<>();
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, memberId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                // Combine title and author nicely for display
                String titleWithAuthor = rs.getString("title") + " by " + rs.getString("author");
                titles.add(titleWithAuthor);
            }
        }
        return titles;
    }
}
