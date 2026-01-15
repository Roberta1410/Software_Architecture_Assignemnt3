package org.example.structural.service;

import org.example.structural.entity.Book;

// Decorator for Featured books
public class FeaturedBookDecorator extends AbstractBookDecorator {

    public FeaturedBookDecorator(Book book) {
        super(book);
        book.setFeatured(true); // mark the book as featured
    }

    @Override
    public String getDescription() {
        return book.getDescription() + " [Featured]";
    }

    @Override
    public double getPrice() {
        return book.getPrice() * 1.1; // optional: 10% markup for featured books
    }
}