package com.soumyaragrawal.bookstore.repository;

import com.soumyaragrawal.bookstore.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends MongoRepository<User, ObjectId> {
    public Optional<User> findByUsername(String username);
}
