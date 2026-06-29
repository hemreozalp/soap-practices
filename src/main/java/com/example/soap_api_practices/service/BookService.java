package com.example.soap_api_practices.service;

import com.example.soap_api_practices.repository.BookRepository;
import org.springframework.stereotype.Service;

import com.example.soap_api_practices.model.Book;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public Book getBookById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }
}
