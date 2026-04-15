package com.bookstore.bookstore_api_cam.service.impl;

import com.bookstore.bookstore_api_cam.model.Book;
import com.bookstore.bookstore_api_cam.repository.BookRepository;
import com.bookstore.bookstore_api_cam.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Book findById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> findByTitle(String title) {
        return bookRepository.findByTitle(title);
    }

    @Override
    @Transactional(readOnly = true)
    public Book findBySlug(String slug) {
        return bookRepository.findBySlug(slug).orElseThrow(() -> new RuntimeException("Book not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> findLowStock() {
        return bookRepository.findLowStockBooks();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> findExpensiveBooks() {
        return bookRepository.findExpensiveBooks();
    }

    @Override
    @Transactional
    public Book save(Book book) {
        if(bookRepository.existsBySlug(book.getSlug())) {
            throw new RuntimeException("Slug ya existe");
        }

        return bookRepository.save(book);
    }


    @Override
    @Transactional
    public Book update(Long id, Book book) {
        Book existing = findById(id);

        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setGenre(book.getGenre());
        existing.setPrice(book.getPrice());
        existing.setStock(book.getStock());
        existing.setMinStock(book.getMinStock());
        existing.setDescription(book.getDescription());
        existing.setSlug(book.getSlug());
        existing.setImageUrl(book.getImageUrl());
        existing.setFileUrl(book.getFileUrl());

        return bookRepository.save(existing);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Book book = findById(id);

        if (book.getStock() > 0) {
            throw new RuntimeException("No se puede eliminar, tiene stock");
        }

        bookRepository.deleteById(id);
    }
}
