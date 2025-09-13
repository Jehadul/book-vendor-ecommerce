package com.a2.book_vendor_ecommerce.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.a2.book_vendor_ecommerce.entity.Book;
import com.a2.book_vendor_ecommerce.entity.User;
import com.a2.book_vendor_ecommerce.repository.BookRepository;
import com.a2.book_vendor_ecommerce.repository.UserRepository;
import com.a2.book_vendor_ecommerce.service.BookService;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {
    
    @Autowired
    private BookRepository bookRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    
    @Override
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }
    
    @Override
    public void saveBook(Book book, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        book.setCreatedBy(user);
        bookRepository.save(book);
    }
    
    @Override
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
    
    @Override
    public List<Book> searchBooks(String keyword) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            return bookRepository.findByTitleContainingIgnoreCase(keyword);
        }
        return bookRepository.findAll();
    }
}