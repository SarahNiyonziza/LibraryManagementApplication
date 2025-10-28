package org.example;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Connection conn = DBConnection.getConnection();
             Scanner sc = new Scanner(System.in)) {

            BookDAO bookDAO = new BookDAO(conn);
            MemberDAO memberDAO = new MemberDAO(conn);
            BorrowingDAO borrowingDAO = new BorrowingDAO(conn);

            boolean running = true;

            while (running) {
                System.out.println("""
                Library Management System
                    1. Add Book
                    2. Add Member
                    3. Borrow Book
                    4. Delete Member
                    5. Update Book
                    6. Return Book
                    7. View Borrowed Books
                    8. Exit
                   
                """);

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                try {
                    switch (choice) {
                        case 1 -> {
                            System.out.print("Enter Book Title: ");
                            String title = sc.nextLine();
                            System.out.print("Enter Author: ");
                            String author = sc.nextLine();
                            Book book = new Book(title, author);
                            bookDAO.addBook(book);
                        }
                        case 2 -> {
                            System.out.print("Enter Member Name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter Member Age: ");
                            String age = sc.nextLine();
                            Member member = new Member(name, age);
                            memberDAO.addMember(member);
                        }
                        case 3 -> {
                            System.out.print("Enter Member ID: ");
                            int member_id = sc.nextInt();
                            System.out.print("Enter Book_name: ");
                            String book_name = sc.nextLine();
                            borrowingDAO.borrowBook(member_id, book_name);
                        }
                        case 4 -> {
                            System.out.print("Enter Member ID to delete: ");
                            int memberId = sc.nextInt();
                            memberDAO.deleteMember(memberId);
                        }
                        case 5 -> {
                            System.out.print("Enter Book ID to update: ");
                            int bookId = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter new Title: ");
                            String newTitle = sc.nextLine();
                            System.out.print("Enter new Author: ");
                            String newAuthor = sc.nextLine();
                            Book bookToUpdate = new Book(newTitle, newAuthor);
                            bookToUpdate.setBookId(bookId);
                            bookDAO.updateBook(bookToUpdate);
                        }
                        case 6 -> {
                            System.out.print("Enter Member ID: ");
                            int member_id = sc.nextInt();
                            System.out.print("Enter Book ID: ");
                            String book_name = sc.nextLine();
                            borrowingDAO.returnBook(member_id, book_name);
                        }
                        case 7 -> {
                            List<String> borrowed = borrowingDAO.listBorrowedBooks();
                            System.out.println(" Members with borrowed books:");
                            borrowed.forEach(System.out::println);
                        }
                        case 8 -> {
                            System.out.println(" Exiting... Goodbye!");
                            running = false;
                        }
                        default -> System.out.println(" Invalid choice! Please try again.");
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
