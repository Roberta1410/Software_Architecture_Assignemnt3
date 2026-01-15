package org.example.structural.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private double price;

    // Flags for Decorator pattern
    private boolean featured = false;
    private boolean bestseller = false;

    // Basic description
    public String getDescription() {
        String desc = title + " by " + author;
        if (featured) desc += " [Featured]";
        if (bestseller) desc += " [Bestseller]";
        return desc;
    }
}
