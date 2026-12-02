package com.example.demo.library_demo.model;

public class BorrowRequest {
    private long bookId;
    private long memberId;
    public BorrowRequest(){
        
    }
    public long getBookId() {
        return bookId;
    }
    public void setBookId(long bookId) {
        this.bookId = bookId;
    }
    public long getMemberId() {
        return memberId;
    }
    public void setMemberId(long memberId) {
        this.memberId = memberId;
    }
    
}

