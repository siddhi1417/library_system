package com.example.librarySystem.controller;

import com.example.librarySystem.entity.Book;
import com.example.librarySystem.service.BookService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/lib")
    public List<Book> getBook(){
        return bookService.getAllBooks();
    }
}
