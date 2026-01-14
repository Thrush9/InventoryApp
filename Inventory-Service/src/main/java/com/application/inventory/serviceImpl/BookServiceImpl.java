package com.application.inventory.serviceImpl;


import com.application.inventory.client.UserGraphqlClient;
import com.application.inventory.entity.BookEntity;
import com.application.inventory.model.Book;
import com.application.inventory.model.UserResponse;
import com.application.inventory.repository.BookRepository;
import com.application.inventory.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserGraphqlClient userGraphqlClient;

    @Override
    public List<Book> findAll() {
        List<BookEntity> bookEntity = bookRepository.findAll();
        List<Book> booksList = objectMapper.convertValue(bookEntity, new TypeReference<List<Book>>() {
        });
        UserResponse userResponse = userGraphqlClient.fetchUsers();
        userResponse.getUserList().forEach(System.out::println);
        return booksList;
    }

    @Override
    public Book findById(Integer id) throws Exception {
        Optional<BookEntity> bookEntity = bookRepository.findById(id);
        if (bookEntity.isPresent()) {
            Book book = objectMapper.convertValue(bookEntity.get(), Book.class);
            UserResponse userResponse = userGraphqlClient.fetchUserById(id);
            System.out.println(userResponse.getUser().toString());
            return book;
        } else {
            throw new Exception("Book not found with given Id :: " + id);
        }
    }

    @Override
    public Book save(Book book) throws Exception {
        try {
            BookEntity bookEntity = new BookEntity();
            bookEntity.setAuthor(book.getAuthor());
            bookEntity.setGenre(book.getGenre());
            bookEntity.setName(book.getName());
            bookEntity = bookRepository.save(bookEntity);
            Book saved = objectMapper.convertValue(bookEntity, Book.class);
            return saved;
        } catch (Exception e) {
            throw new Exception("Failed to save user");
        }
    }

}
