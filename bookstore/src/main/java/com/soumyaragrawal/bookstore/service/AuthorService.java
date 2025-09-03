package com.soumyaragrawal.bookstore.service;


import com.soumyaragrawal.bookstore.dto.AddAuthorDto;
import com.soumyaragrawal.bookstore.dto.SuccessDto;
import com.soumyaragrawal.bookstore.entity.Author;
import com.soumyaragrawal.bookstore.repository.AuthorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepo authorRepo;
    public SuccessDto addAuthor(AddAuthorDto addAuthorDto){
        if(addAuthorDto.getUsername()==null || addAuthorDto.getUsername().equals("")) throw new IllegalArgumentException("Username is mandatory");
       Author author= authorRepo.findByUsername(addAuthorDto.getUsername()).orElse(null);

       if(author!=null) throw new IllegalArgumentException("Try with a different username");
       author=new Author();
       author.setName(addAuthorDto.getName());
       author.setUsername(addAuthorDto.getUsername());
       author.setWorkCount(addAuthorDto.getWorkCount());

       authorRepo.save(author);
       return new SuccessDto("Author created successfully", HttpStatus.CREATED);
    }
}
