package com.library.service;

import com.library.dao.BookDAO;
import com.library.model.Book;
import java.util.List;

public class BookService {
    private BookDAO bookDAO = new BookDAO();

    public void addBook(Book book) {
        bookDAO.addBook(book);
    }

    public List<Book> viewBooks() {
        return bookDAO.getAllBooks();
    }

    public void updateBookQuantity(int bookId, int quantity) {
        bookDAO.updateBookQuantity(bookId, quantity);
    }

    public void deleteBook(int bookId) {
        bookDAO.deleteBook(bookId);
    }
}
