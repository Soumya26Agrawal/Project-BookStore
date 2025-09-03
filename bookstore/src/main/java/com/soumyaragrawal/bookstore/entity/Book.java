package com.soumyaragrawal.bookstore.entity;


import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class Book {

    @Id
    private ObjectId id;

    @Indexed(unique = true)
    @NonNull
    private String title;

    private boolean availability;
    private int price;

    private int availabilityCount;
    @DBRef(lazy = false)
    @NonNull
    private Author author;

    public Book( String title, boolean availability, int price, int availabilityCount, Author author) {
        this.title = title;
        this.availability = availability;
        this.price = price;
        this.availabilityCount = availabilityCount;
        this.author = author;
    }


    public Book(){}
    public Object getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isAvailability() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getAvailabilityCount() {
        return availabilityCount;
    }

    public void setAvailabilityCount(int availabilityCount) {
        this.availabilityCount = availabilityCount;
    }


}
