package com.soumyaragrawal.bookstore.controller;

import com.soumyaragrawal.bookstore.dto.AddBookDto;
import com.soumyaragrawal.bookstore.dto.FailureDto;
import com.soumyaragrawal.bookstore.dto.SuccessDto;
import com.soumyaragrawal.bookstore.entity.Book;
import com.soumyaragrawal.bookstore.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;
    @PostMapping("/addBook")

    public ResponseEntity<?> addBook(@RequestBody AddBookDto bookDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.addBook(bookDto));
    }
    @GetMapping("/getAll")
    public ResponseEntity<List<Book>> getAllBooks(){
        return ResponseEntity.status(HttpStatus.OK).body(bookService.getAllBooks());
    }
    @GetMapping("/getAllPaged")
    public ResponseEntity<List<Book>> getAllBooksPaginated(@RequestParam int page,@RequestParam int size, @RequestParam String sortBy, @RequestParam String direction){
        List<Book> books=bookService.getAllBooksPaginated(page,size,sortBy,direction);
        return ResponseEntity.status(HttpStatus.OK).body(books);
    }

    @GetMapping("/getByTitle/{title}")

    public ResponseEntity<?> getBookByTitle(@PathVariable String title){
        Book book=bookService.getBookByTitle(title);
        if(book==null)
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new FailureDto("No book with the title exists",HttpStatus.NOT_FOUND));
        else
            return ResponseEntity.status(HttpStatus.OK).body(book);
    }
    @GetMapping("/getByAuthor/{username}")

    public ResponseEntity<?> getBooksByAuthor(@PathVariable String username){
        List<Book> books=bookService.getBooksByAuthor(username);
            return ResponseEntity.status(HttpStatus.OK).body(books);
    }
    @GetMapping("/getByAvailPrice")

    public ResponseEntity< List<Book>> getBooksByAvailPrice(@RequestParam boolean available,@RequestParam int price){
       List<Book> books= bookService.getBooksByAvailPrice(available,price);
       return ResponseEntity.status(HttpStatus.OK).body(books);
    }

     @GetMapping("/getByPriceSort")

    public ResponseEntity< List<Book>> getBooksByPriceSorted(){
       List<Book> books= bookService.getBooksByPriceSorted();
       return ResponseEntity.status(HttpStatus.OK).body(books);
    }



}
