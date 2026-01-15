package org.example.structural.controller;

import io.swagger.annotations.ApiParam;
import org.example.structural.dto.BookDto;
import org.example.structural.entity.Book;
import org.example.structural.service.LibraryFacade;
import org.example.structural.utils.BookMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/books")
public class LibraryController {

    private final LibraryFacade libraryFacade;

    @Autowired
    public LibraryController(LibraryFacade libraryFacade) {
        this.libraryFacade = libraryFacade;
    }

    @Operation(summary = "Retrieve all books", description = "Returns a list of all books in the library as BookDto objects")
    @GetMapping
    public List<BookDto> getAllBooks() {
        return libraryFacade.getAllBooks()
                .stream()
                .map(BookMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Get a book by ID", description = "Provide an ID to lookup a specific book in the library")
    @GetMapping("/{id}")
    public BookDto getBookById(@ApiParam("ID of the book to retrieve") @PathVariable Long id) {
        Book book = libraryFacade.getBookById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id " + id));
        return BookMapper.toDTO(book);
    }

    @Operation(summary = "Add a new book", description = "Adds a new book to the library and returns the saved BookDto object")
    @PostMapping
    public BookDto addBook(@ApiParam("BookDto object to be added") @RequestBody BookDto bookDto) {
        Book book = BookMapper.toEntity(bookDto);
        Book savedBook = libraryFacade.addBook(book);
        return BookMapper.toDTO(savedBook);
    }

    @Operation(summary = "Update an existing book", description = "Updates an existing book by ID with new information from the BookDto object")
    @PutMapping("/{id}")
    public BookDto updateBook(
            @ApiParam("ID of the book to update") @PathVariable Long id,
            @ApiParam("Updated BookDto object") @RequestBody BookDto updatedBookDto) {
        Book updatedBook = BookMapper.toEntity(updatedBookDto);
        Book savedBook = libraryFacade.updateBook(id, updatedBook);
        return BookMapper.toDTO(savedBook);
    }

    @Operation(summary = "Delete a book by ID", description = "Deletes the book with the specified ID from the library")
    @DeleteMapping("/{id}")
    public void deleteBook(@ApiParam("ID of the book to delete") @PathVariable Long id) {
        libraryFacade.deleteBook(id);
    }

    @Operation(summary = "Mark a book as Featured", description = "Marks the specified book as Featured")
    @PostMapping("/{id}/featured")
    public BookDto markAsFeatured(@PathVariable Long id) {
        Book book = libraryFacade.markBookAsFeatured(id);
        return BookMapper.toDTO(book);
    }

    @Operation(summary = "Mark a book as Bestseller", description = "Marks the specified book as Bestseller")
    @PostMapping("/{id}/bestseller")
    public BookDto markAsBestseller(@PathVariable Long id) {
        Book book = libraryFacade.markBookAsBestseller(id);
        return BookMapper.toDTO(book);
    }

    @Operation(summary = "Get all Featured books", description = "Returns all books marked as Featured")
    @GetMapping("/featured")
    public List<BookDto> getFeaturedBooks() {
        return libraryFacade.getFeaturedBooks()
                .stream()
                .map(BookMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Operation(summary = "Get all Bestseller books", description = "Returns all books marked as Bestseller")
    @GetMapping("/bestseller")
    public List<BookDto> getBestsellerBooks() {
        return libraryFacade.getBestsellerBooks()
                .stream()
                .map(BookMapper::toDTO)
                .collect(Collectors.toList());
    }
}
