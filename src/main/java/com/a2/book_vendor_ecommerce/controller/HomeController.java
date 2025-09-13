package com.a2.book_vendor_ecommerce.controller;

import com.bookvendor.entity.Book;
import com.bookvendor.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    
    @Autowired
    private BookService bookService;
    
    @GetMapping("/")
    public String home(Model model, @RequestParam(value = "search", required = false) String search) {
        if (search != null && !search.trim().isEmpty()) {
            model.addAttribute("books", bookService.searchBooks(search));
            model.addAttribute("search", search);
        } else {
            model.addAttribute("books", bookService.getAllBooks());
        }
        return "index";
    }
}