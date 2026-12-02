package com.example.demo.library_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/borrowBook")
public class BorrowBookController {

    @GetMapping 
    public String borrowBook(){
        return "This is Borrow Book page";
    }
}
