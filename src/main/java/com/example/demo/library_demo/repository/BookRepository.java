package com.example.demo.library_demo.repository;

import com.example.demo.library_demo.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<BookEntity,Long> {

}
 