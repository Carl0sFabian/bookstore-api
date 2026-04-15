package com.bookstore.bookstore_api_cam.repository;

import com.bookstore.bookstore_api_cam.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByTitle(String title);
    Optional<Book> findBySlug(String slug);
    boolean existsBySlug(String slug);

    @Query("SELECT b FROM Book b WHERE b.stock < b.minStock")
    List<Book> findLowStockBooks();

    @Query(value = "SELECT * FROM books WHERE price > 50", nativeQuery = true)
    List<Book> findExpensiveBooks();
}
