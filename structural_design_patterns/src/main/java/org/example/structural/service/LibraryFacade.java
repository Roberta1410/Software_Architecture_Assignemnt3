package org.example.structural.service;

import org.example.structural.entity.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class LibraryFacade {

    @Autowired
    private BookService bookService;

    // Add a book through the service
    public Book addBook(Book book) {
        return bookService.addBook(book);
    }

    // Mark a book as Featured
    public Book markBookAsFeatured(Long bookId) {
        Book book = bookService.getBookById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found with id " + bookId));
        FeaturedBookDecorator featuredBook = new FeaturedBookDecorator(book);
        return bookService.updateBook(bookId, book); // update the book with featured flag
    }

    // Mark a book as Bestseller
    public Book markBookAsBestseller(Long bookId) {
        Book book = bookService.getBookById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found with id " + bookId));
        BestsellerBookDecorator bestsellerBook = new BestsellerBookDecorator(book);
        return bookService.updateBook(bookId, book); // update the book with bestseller flag
    }

    // Get all featured books
    public List<Book> getFeaturedBooks() {
        return bookService.getAllBooks()
                .stream()
                .filter(Book::isFeatured)
                .collect(Collectors.toList());
    }

    // Get all bestseller books
    public List<Book> getBestsellerBooks() {
        return bookService.getAllBooks()
                .stream()
                .filter(Book::isBestseller)
                .collect(Collectors.toList());
    }

}
