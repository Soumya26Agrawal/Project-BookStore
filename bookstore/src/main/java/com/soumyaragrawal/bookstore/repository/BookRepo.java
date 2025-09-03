package com.soumyaragrawal.bookstore.repository;


import com.soumyaragrawal.bookstore.entity.Author;
import com.soumyaragrawal.bookstore.entity.Book;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface BookRepo extends MongoRepository<Book, ObjectId> {
    public Optional<Book> findByTitle(String title);
    public List<Book> findByAuthor(Author author);
}
