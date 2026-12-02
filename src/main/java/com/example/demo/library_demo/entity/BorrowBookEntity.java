package com.example.demo.library_demo.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table (name="TBL_BORROW")
public class BorrowBookEntity {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name="BORROW_ID",nullable=false)
    private Long borrowId;
    @ManyToOne 
    @JoinColumn (name ="BOOK_ID" ,nullable = false)
    private BookEntity book;
    @ManyToOne 
    @JoinColumn (name="MEMBER_ID")
    private  MemberEntity member;
    @Column (name="BORROW_DATA")
    private LocalDate borrowDate;
    @Column (name = "RTURN_DATA")
    private LocalDate returnDate;

    public Long getBorrowId() {
        return borrowId;
    }
    public void setBorrowId(Long borrowId) {
        this.borrowId = borrowId;
    }
    public BookEntity getBook() {
        return book;
    }
    public void setBook(BookEntity book) {
        this.book = book;
    }
    public MemberEntity getMember() {
        return member;
    }
    public void setMember(MemberEntity member) {
        this.member = member;
    }
    public LocalDate getBorrowDate() {
        return borrowDate;
    }
    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }
    public LocalDate getReturnDate() {
        return returnDate;
    }
    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    

}
