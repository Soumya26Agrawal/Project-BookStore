package com.soumyaragrawal.bookstore.service;


import com.soumyaragrawal.bookstore.dto.AddBookDto;
import com.soumyaragrawal.bookstore.dto.SuccessDto;
import com.soumyaragrawal.bookstore.entity.Author;
import com.soumyaragrawal.bookstore.entity.Book;
import com.soumyaragrawal.bookstore.repository.AuthorRepo;
import com.soumyaragrawal.bookstore.repository.BookRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepo bookRepo;
    @Autowired
    private AuthorRepo authorRepo;

    @Autowired
    private MongoTemplate mongoTemplate;

    public SuccessDto addBook(AddBookDto bookDto) {
        if (bookDto.getAuthor() == null || bookDto.getAuthor().equals(""))
            throw new IllegalArgumentException("Author is mandatory");
        if (bookDto.getTitle() == null || bookDto.getTitle().equals(""))
            throw new IllegalArgumentException("Title is mandatory");
        Author author = authorRepo.findByUsername(bookDto.getAuthor()).orElseThrow(() -> new UsernameNotFoundException("Author does not exist"));
        Book book = bookRepo.findByTitle(bookDto.getTitle()).orElse(null);
        if (book != null) throw new IllegalArgumentException("Book with the title already exists");
        book = new Book(bookDto.getTitle(), bookDto.isAvailability(), bookDto.getPrice(), bookDto.getAvailabilityCount(), author);
//    try{
        bookRepo.save(book);
        return new SuccessDto("Book created successfully", HttpStatus.CREATED);
//    }
//    catch(Exception ex){
//        throw ex;
//    }
    }

    public List<Book> getAllBooks() {
        List<Book> books = bookRepo.findAll();
        return books;
    }

    public Book getBookByTitle(String title) {
        Book book = bookRepo.findByTitle(title).orElse(null);
        if (book != null) return book;
        else return null;
    }

    public List<Book> getBooksByAuthor(String username) {
        Author author = authorRepo.findByUsername(username).orElse(null);
        if (author == null) throw new UsernameNotFoundException("Author does not exist");
        ObjectId authorId = author.getId();
        List<Book> books = bookRepo.findByAuthor(author);
        return books;
    }

    public List<Book> getBooksByAvailPrice(boolean available, int price) {
        Query query = new Query();
        query.addCriteria(Criteria.where("availability").is(available));
        query.addCriteria(Criteria.where("price").is(price));
        List<Book> books = mongoTemplate.find(query, Book.class);
        // remove method for deletion
        return books;
    }

    public List<Book> getBooksByPriceSorted() {
        Query query = new Query();
        query.with(Sort.by(Sort.Direction.ASC, "price"));
        List<Book> books = mongoTemplate.find(query, Book.class);
        return books;
    }

    public List<Book> getAllBooksPaginated(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Book> bookPage = bookRepo.findAll(pageable);
        return bookPage.getContent();
//        books.getContent() → List of Book objects (the actual data).
//
//        books.getTotalPages() → Total number of pages.
//
//        books.getTotalElements() → Total number of records.
//
//        books.getNumber() → Current page number (starts at 0).
//
//                books.getSize() → Page size (how many per page).
//
//        books.hasNext() / books.hasPrevious() → Whether there are more pages.
    }
}

//Note
// Sending ResponseEntity from service to controller is not a recommended approach but technically correct.