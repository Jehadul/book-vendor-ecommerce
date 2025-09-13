package com.a2.book_vendor_ecommerce.controller;

import com.bookvendor.entity.Book;
import com.bookvendor.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
public class UserController {
    
    @Autowired
    private BookService bookService;
    
    @GetMapping("/dashboard")
    public String userDashboard(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "user/dashboard";
    }
    
    @GetMapping("/books")
    public String viewBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "user/books";
    }
    
    @GetMapping("/books/{id}")
    public String viewBookDetail(@PathVariable Long id, Model model) {
        Book book = bookService.getBookById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid book id: " + id));
        model.addAttribute("book", book);
        return "user/book-detail";
    }
}