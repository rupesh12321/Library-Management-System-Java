package com.library.main;

import com.library.model.Book;
import com.library.service.BookService;
import java.util.List;
import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookService service = new BookService();
        int choice;
        do {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Update Book Quantity");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    service.addBook(new Book(id, title, author, qty));
                    break;

                case 2:
                    List<Book> books = service.viewBooks();
                    if (books.isEmpty()) {
                        System.out.println("No books found.");
                    } else {
                        books.forEach(System.out::println);
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID to Update: ");
                    int updateId = sc.nextInt();
                    System.out.print("Enter New Quantity: ");
                    int newQty = sc.nextInt();
                    service.updateBookQuantity(updateId, newQty);
                    break;

                case 4:
                    System.out.print("Enter Book ID to Delete: ");
                    int delId = sc.nextInt();
                    service.deleteBook(delId);
                    break;

                case 5:
                    System.out.println("Exiting Library Management System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
        sc.close();
    }
}
