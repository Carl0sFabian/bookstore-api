package com.bookstore.bookstore_api_cam.service;

import com.bookstore.bookstore_api_cam.model.Book;

import java.util.List;

public interface BookService {
    List<Book> findAll();
    Book findById(Long id);
    List<Book> findByTitle(String title);
    Book findBySlug(String slug);
    List<Book> findLowStock();
    List<Book> findExpensiveBooks();

    Book save(Book book);
    Book update(Long id, Book book);
    void delete(Long id);
}
