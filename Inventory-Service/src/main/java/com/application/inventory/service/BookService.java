package com.application.inventory.service;

import com.application.inventory.model.Book;

import java.util.List;

public interface BookService {
    List<Book> findAll();

    Book findById(Integer id) throws Exception;

    Book save(Book book) throws Exception;
}