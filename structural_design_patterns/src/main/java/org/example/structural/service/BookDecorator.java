package org.example.structural.service;

import org.example.structural.entity.Book;

public abstract class AbstractBookDecorator implements BookDecorator {
    protected Book book;

    public AbstractBookDecorator(Book book) {
        this.book = book;
    }

    @Override
    public double getPrice() {
        return book.getPrice(); // default implementation
    }
}
