package org.example.structural.repository;


import org.example.structural.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.*;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByFeaturedTrue();
    List<Book> findByBestsellerTrue();
    List<Book> findByAuthor(String author);

}
