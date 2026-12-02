package com.example.demo.library_demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name ="TBL_BOOK ")
public class BookEntity {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name="BOOK_ID")
    private Long bookId; 
    @Column (name="ISBN")
    private String isbn;
    @Column (name="TITLE")
    private String title;
    @Column (name="AUTHOR")
    private String author;
    public Long getBookId() {
        return bookId;
    }
    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }
    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    

    

}
