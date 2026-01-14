package com.application.inventory.controller;

import com.application.inventory.model.Book;
import com.application.inventory.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/getAllBooks")
    public ResponseEntity<?> fetchAllBooks() {
        List<Book> booksList = bookService.findAll();
        return new ResponseEntity<>(booksList, HttpStatus.OK);
    }

    @GetMapping("/getBookById/{id}")
    public ResponseEntity<?> fetchBookById(@PathVariable("id") Integer id) throws Exception {
        Book searchbook = bookService.findById(id);
        return new ResponseEntity<>(searchbook, HttpStatus.OK);
    }

    @PostMapping("/saveBook")
    public ResponseEntity<?> saveBook(@RequestBody Book book) throws Exception {
        Book saved = bookService.save(book);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleException(Exception exp) {
        return new ResponseEntity<>(exp.getMessage(), HttpStatus.NOT_FOUND);
    }


}
