package com.soumyaragrawal.bookstore.repository;

import com.soumyaragrawal.bookstore.entity.Author;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthorRepo extends MongoRepository<Author, ObjectId> {
    public Optional<Author> findByUsername(String username);

}
