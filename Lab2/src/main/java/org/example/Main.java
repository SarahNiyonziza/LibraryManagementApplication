package org.example;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("Database connected successfully.");

            // DAO objects
            BookDAO bookDAO = new BookDAO(conn);
            MemberDAO memberDAO = new MemberDAO(conn);
            BorrowingDAO borrowingDAO = new BorrowingDAO(conn);

            // Add book
            Book newBook = new Book(0, "Java Programming", "James Gosling");
            bookDAO.addBook(newBook);
            System.out.println("New book added: " + newBook.getTitle());

            // Add member
            Member newMember = new Member(1, "John Doe");
            memberDAO.addMember(newMember);
            System.out.println("Member added: " + newMember.getName());

            // Borrow book
            borrowingDAO.addBorrowing(newMember.getMemberId(), newBook.getTitle());
            System.out.println("Book borrowed successfully by member ID: " + newMember.getMemberId());

            // Display borrowed books
            List<String> borrowedBooks = borrowingDAO.getBorrowedBooksByMember(newMember.getMemberId());
            System.out.println("Borrowed books for " + newMember.getName() );
            for (String info : borrowedBooks) {
                System.out.println("- " + info);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
