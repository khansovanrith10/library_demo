package com.example.demo.library_demo.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.demo.library_demo.entity.BookEntity;
import com.example.demo.library_demo.entity.BorrowBookEntity;
import com.example.demo.library_demo.entity.MemberEntity;
import com.example.demo.library_demo.model.BorrowRequest;
import com.example.demo.library_demo.repository.BookRepository;
import com.example.demo.library_demo.repository.BorrowRepository;
import com.example.demo.library_demo.repository.MemberRepository;

@Service 
public class BorrowBookService {
    @Autowired BorrowRepository borrowRepository;
    @Autowired BookRepository bookRepository;
    @Autowired MemberRepository memberRepository;
    @PostMapping 
    public BorrowBookEntity saveBorrowBook( 
        @RequestBody BorrowRequest borrowRequest
    ){
        try {
            BookEntity bookEntity = bookRepository.findById(borrowRequest.getBookId()).orElseThrow();
            MemberEntity memberEntity = memberRepository.findById(borrowRequest.getMemberId()).orElseThrow();
            BorrowBookEntity borrow = new BorrowBookEntity();
            borrow.setBook(bookEntity);
            borrow.setMember(memberEntity);
            return borrowRepository.save(borrow);
        } catch (Exception e) {
            System.out.println(e);
        };
            return null;
        
    }


}
