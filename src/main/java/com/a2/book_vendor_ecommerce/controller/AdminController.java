package com.a2.book_vendor_ecommerce.controller;

import com.bookvendor.entity.Book;
import com.bookvendor.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private BookService bookService;
    
    @GetMapping("/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "admin/dashboard";
    }
    
    @GetMapping("/books")
    public String manageBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "admin/books";
    }
    
    @GetMapping("/books/add")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "admin/add-book";
    }
    
    @PostMapping("/books/add")
    public String addBook(@Valid @ModelAttribute Book book, BindingResult result, Principal principal) {
        if (result.hasErrors()) {
            return "admin/add-book";
        }
        bookService.saveBook(book, principal.getName());
        return "redirect:/admin/books";
    }
    
    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/admin/books";
    }
}