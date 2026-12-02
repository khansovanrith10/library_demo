package com.example.demo.library_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.library_demo.entity.BookEntity;
import com.example.demo.library_demo.repository.BookRepository;

@RestController 
@RequestMapping ("/book")
public class BookController {
    @Autowired 
    BookRepository bookRepository;
    @PostMapping 
    public BookEntity saveBook(
        @RequestBody BookEntity book
    ){
        return bookRepository.save(book);
    }
    
}
