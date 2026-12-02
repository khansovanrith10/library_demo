package com.example.demo.library_demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.library_demo.entity.BookEntity;
import com.example.demo.library_demo.repository.BookRepository;

@Service 
public class BookService {
    @Autowired
    BookRepository bookRepository;
    public BookEntity save(BookEntity book){
        return  bookRepository.save((book));
    }
}
