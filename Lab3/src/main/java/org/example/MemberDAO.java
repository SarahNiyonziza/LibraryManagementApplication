package org.example;

import java.sql.*;

public class MemberDAO {
    private final Connection conn;

    public MemberDAO(Connection conn) {

        this.conn = conn;
    }


    public void addMember(Member member) throws SQLException {
        String sql = "INSERT INTO member (name, age) VALUES (?, ?) RETURNING member_id";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, member.getName());
            stmt.setString(2, member.getAge());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                member.setMemberId(rs.getInt("member_id"));
            }
        }
        System.out.println("Member added successfully!");
    }

    public void deleteMember(int memberId) throws SQLException {



        String deleteSql = "DELETE FROM member WHERE member_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(deleteSql)) {
            stmt.setInt(1, memberId);
            int rowsDeleted = stmt.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("🗑 Member with ID " + memberId + " deleted successfully!");
            } else {
                System.out.println(" No member deleted. Please check the ID again.");
            }
        }
    }
}
