package org.example;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MemberDAO {
    private final Connection conn;

    public MemberDAO(Connection conn) {
        this.conn = conn;
    }

    public void addMember(Member member) throws SQLException {
        String sql = "INSERT INTO member (name) VALUES (?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, member.getName());
            stmt.executeUpdate();
        }
    }

    public void updateMember(int memberId, String Name) throws SQLException {
        String sql = "UPDATE member SET Name= ? WHERE memberId = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, Name);
            stmt.setInt(2, memberId);
            stmt.executeUpdate();
        }
    }

    public void deleteMember(int memberId) throws SQLException {
        String sql = "DELETE FROM member WHERE memberId = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, memberId);
            stmt.executeUpdate();
        }
    }

    public void updateMemberName(int MemberId, String mutoni) {

    }


//    public void updateMemberName(int i, String mutoni) {
//        String sql = "UPDATE members SET Name= ? WHERE member_id = ?";
//        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
//            stmt.setString(1, newName);
//            stmt.setInt(2, memberId);
//            stmt.executeUpdate();
        }

