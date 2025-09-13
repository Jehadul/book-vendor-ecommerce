package com.a2.book_vendor_ecommerce.service;

import java.util.List;
import java.util.Optional;

import com.a2.book_vendor_ecommerce.entity.Book;

public interface BookService {
    List<Book> getAllBooks();
    Optional<Book> getBookById(Long id);
    void saveBook(Book book, String username);
    void deleteBook(Long id);
    List<Book> searchBooks(String keyword);
}